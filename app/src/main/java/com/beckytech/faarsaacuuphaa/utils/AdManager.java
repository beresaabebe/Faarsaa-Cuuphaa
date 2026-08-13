package com.beckytech.faarsaacuuphaa.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowMetrics;

import androidx.annotation.NonNull;

import com.beckytech.faarsaacuuphaa.R;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;

public class AdManager {
    private static final String PREF_NAME = "ad_prefs";
    private static final String KEY_ADS_OFF_UNTIL = "ads_off_until";
    private static AdManager instance;
    private final SharedPreferences sharedPreferences;

    // AdMob Ads
    private InterstitialAd mInterstitialAd;
    private RewardedAd mRewardedAd;
    private RewardedInterstitialAd mRewardedInterstitialAd;

    private boolean isUnityInitialized = false;

    private AdManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        
        // Initialize AdMob
        MobileAds.initialize(context, initializationStatus -> {
            loadInterstitialAd(context);
            loadRewardedAd(context);
            loadRewardedInterstitialAd(context);
        });

        // Initialize Unity Ads
        UnityAds.initialize(context, context.getString(R.string.unity_app_id), false, new IUnityAdsInitializationListener() {
            @Override
            public void onInitializationComplete() {
                isUnityInitialized = true;
                // Preload Unity ads if AdMob is null
                if (mInterstitialAd == null) loadUnityInterstitial(context);
                if (mRewardedAd == null) loadUnityRewarded(context);
            }

            @Override
            public void onInitializationFailed(UnityAds.UnityAdsInitializationError error, String message) {
                isUnityInitialized = false;
            }
        });
    }

    public static synchronized AdManager getInstance(Context context) {
        if (instance == null) {
            instance = new AdManager(context.getApplicationContext());
        }
        return instance;
    }

    public boolean areAdsEnabled() {
        long offUntil = sharedPreferences.getLong(KEY_ADS_OFF_UNTIL, 0);
        return System.currentTimeMillis() > offUntil;
    }

    public void setAdsOffForTenMinutes() {
        long offUntil = System.currentTimeMillis() + (10 * 60 * 1000);
        sharedPreferences.edit().putLong(KEY_ADS_OFF_UNTIL, offUntil).apply();
    }

    public void setAdsOn() {
        sharedPreferences.edit().putLong(KEY_ADS_OFF_UNTIL, 0).apply();
    }

    // --- Banner Ads ---

    public void loadBannerAd(Activity activity, ViewGroup adContainer) {
        if (!areAdsEnabled()) {
            adContainer.setVisibility(View.GONE);
            return;
        }
        loadAdMobBanner(activity, adContainer);
    }

    private void loadAdMobBanner(Activity activity, ViewGroup adContainer) {
        adContainer.setVisibility(View.VISIBLE);
        AdView adView = new AdView(activity);
        adView.setAdUnitId(activity.getString(R.string.google_banner_ads_unit_id));
        adView.setAdSize(getAdSize(activity));

        adView.setAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                // Fallback to Unity
                loadUnityBanner(activity, adContainer);
            }
        });

        adContainer.removeAllViews();
        adContainer.addView(adView);
        adView.loadAd(new AdRequest.Builder().build());
    }

    private void loadUnityBanner(Activity activity, ViewGroup adContainer) {
        if (!isUnityInitialized) {
            adContainer.setVisibility(View.GONE);
            return;
        }

        BannerView bannerView = new BannerView(activity, activity.getString(R.string.unity_banner_id), new UnityBannerSize(320, 50));
        bannerView.setListener(new BannerView.IListener() {
            @Override
            public void onBannerLoaded(BannerView bannerAdView) {
                adContainer.removeAllViews();
                adContainer.addView(bannerAdView);
                adContainer.setVisibility(View.VISIBLE);
            }

            @Override
            public void onBannerFailedToLoad(BannerView bannerAdView, BannerErrorInfo errorInfo) {
                // If Unity fails, try AdMob again or hide
                adContainer.setVisibility(View.GONE);
            }

            @Override
            public void onBannerClick(BannerView bannerAdView) {}

            @Override
            public void onBannerLeftApplication(BannerView bannerAdView) {}

            @Override
            public void onBannerShown(BannerView bannerAdView) {}
        });

        bannerView.load();
    }

    private AdSize getAdSize(Activity activity) {
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int adWidthPixels = displayMetrics.widthPixels;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowMetrics windowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
            adWidthPixels = windowMetrics.getBounds().width();
        }
        float density = displayMetrics.density;
        int adWidth = (int) (adWidthPixels / density);
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(activity, adWidth);
    }

    // --- Interstitial Ads ---

    public void loadInterstitialAd(Context context) {
        if (!areAdsEnabled()) return;

        InterstitialAd.load(context, context.getString(R.string.google_interstitial_ads_unit_id), new AdRequest.Builder().build(),
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        mInterstitialAd = interstitialAd;
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        mInterstitialAd = null;
                        // Fallback to Unity Interstitial
                        loadUnityInterstitial(context);
                    }
                });
    }

    private void loadUnityInterstitial(Context context) {
        if (!isUnityInitialized) return;
        UnityAds.load(context.getString(R.string.unity_interstitial_id), new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String placementId) {}

            @Override
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {
                // If Unity fails, try AdMob again after a delay
                // To avoid infinite loop, we just stop here but next show call will trigger reload
            }
        });
    }

    public void showInterstitialAd(Activity activity) {
        if (!areAdsEnabled()) return;

        if (mInterstitialAd != null) {
            mInterstitialAd.show(activity);
            mInterstitialAd = null;
            loadInterstitialAd(activity);
        } else if (isUnityInitialized) {
            UnityAds.show(activity, activity.getString(R.string.unity_interstitial_id), new UnityAdsShowOptions(), new IUnityAdsShowListener() {
                @Override
                public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                    loadInterstitialAd(activity);
                }

                @Override
                public void onUnityAdsShowStart(String placementId) {}

                @Override
                public void onUnityAdsShowClick(String placementId) {}

                @Override
                public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                    loadInterstitialAd(activity);
                }
            });
        } else {
            loadInterstitialAd(activity);
        }
    }

    // --- Rewarded Ads ---

    public void loadRewardedAd(Context context) {
        if (!areAdsEnabled()) return;

        RewardedAd.load(context, context.getString(R.string.google_rewarded_ads_unit_id), new AdRequest.Builder().build(),
                new RewardedAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                        mRewardedAd = rewardedAd;
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        mRewardedAd = null;
                        loadUnityRewarded(context);
                    }
                });
    }

    private void loadUnityRewarded(Context context) {
        if (!isUnityInitialized) return;
        UnityAds.load(context.getString(R.string.unity_rewarded_id), new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String placementId) {}

            @Override
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {}
        });
    }

    public void showRewardedAd(Activity activity) {
        if (!areAdsEnabled()) return;

        if (mRewardedAd != null) {
            mRewardedAd.show(activity, rewardItem -> {});
            mRewardedAd = null;
            loadRewardedAd(activity);
        } else if (isUnityInitialized) {
            UnityAds.show(activity, activity.getString(R.string.unity_rewarded_id), new UnityAdsShowOptions(), new IUnityAdsShowListener() {
                @Override
                public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                    loadRewardedAd(activity);
                }

                @Override
                public void onUnityAdsShowStart(String placementId) {}

                @Override
                public void onUnityAdsShowClick(String placementId) {}

                @Override
                public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                    loadRewardedAd(activity);
                }
            });
        } else {
            loadRewardedAd(activity);
        }
    }

    // --- Rewarded Interstitial Ads ---

    public void loadRewardedInterstitialAd(Context context) {
        if (!areAdsEnabled()) return;

        RewardedInterstitialAd.load(context, context.getString(R.string.google_rewarded_interstitial_ads_unit_id), new AdRequest.Builder().build(),
                new RewardedInterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull RewardedInterstitialAd rewardedInterstitialAd) {
                        mRewardedInterstitialAd = rewardedInterstitialAd;
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        mRewardedInterstitialAd = null;
                        loadUnityRewarded(context);
                    }
                });
    }

    public void showRewardedInterstitialAd(Activity activity) {
        if (!areAdsEnabled()) return;

        if (mRewardedInterstitialAd != null) {
            mRewardedInterstitialAd.show(activity, rewardItem -> {});
            mRewardedInterstitialAd = null;
            loadRewardedInterstitialAd(activity);
        } else {
            showRewardedAd(activity);
        }
    }

    // --- Native Ads ---

    public interface NativeAdListener {
        void onAdLoaded(NativeAd nativeAd);
        void onAdFailed();
    }

    public void loadNativeAd(Context context, NativeAdListener listener) {
        if (!areAdsEnabled()) {
            listener.onAdFailed();
            return;
        }

        AdLoader adLoader = new AdLoader.Builder(context, context.getString(R.string.google_native_advance_ads_unit_id))
                .forNativeAd(listener::onAdLoaded)
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError adError) {
                        listener.onAdFailed();
                    }
                })
                .build();

        adLoader.loadAd(new AdRequest.Builder().build());
    }
}