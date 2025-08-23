package com.expedia.bookings.launch.referral.invite;

import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class InviteFriendActivity_MembersInjector implements InterfaceC53110b<InviteFriendActivity> {
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public InviteFriendActivity_MembersInjector(InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<FeatureSource> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<SharedPreferences> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        this.signInLauncherProvider = interfaceC83974a;
        this.featureSourceProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.sharedPreferencesProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
    }

    public static InterfaceC53110b<InviteFriendActivity> create(InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<FeatureSource> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<SharedPreferences> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        return new InviteFriendActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static void injectFeatureSource(InviteFriendActivity inviteFriendActivity, FeatureSource featureSource) {
        inviteFriendActivity.featureSource = featureSource;
    }

    public static void injectPointOfSaleSource(InviteFriendActivity inviteFriendActivity, PointOfSaleSource pointOfSaleSource) {
        inviteFriendActivity.pointOfSaleSource = pointOfSaleSource;
    }

    public static void injectSharedPreferences(InviteFriendActivity inviteFriendActivity, SharedPreferences sharedPreferences) {
        inviteFriendActivity.sharedPreferences = sharedPreferences;
    }

    public static void injectSignInLauncher(InviteFriendActivity inviteFriendActivity, SignInLauncher signInLauncher) {
        inviteFriendActivity.signInLauncher = signInLauncher;
    }

    public static void injectTnLEvaluator(InviteFriendActivity inviteFriendActivity, TnLEvaluator tnLEvaluator) {
        inviteFriendActivity.tnLEvaluator = tnLEvaluator;
    }

    public void injectMembers(InviteFriendActivity inviteFriendActivity) {
        injectSignInLauncher(inviteFriendActivity, this.signInLauncherProvider.get());
        injectFeatureSource(inviteFriendActivity, this.featureSourceProvider.get());
        injectPointOfSaleSource(inviteFriendActivity, this.pointOfSaleSourceProvider.get());
        injectSharedPreferences(inviteFriendActivity, this.sharedPreferencesProvider.get());
        injectTnLEvaluator(inviteFriendActivity, this.tnLEvaluatorProvider.get());
    }
}
