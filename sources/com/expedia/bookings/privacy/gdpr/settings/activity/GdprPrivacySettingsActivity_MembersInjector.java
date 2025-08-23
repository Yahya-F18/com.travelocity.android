package com.expedia.bookings.privacy.gdpr.settings.activity;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class GdprPrivacySettingsActivity_MembersInjector implements InterfaceC53110b<GdprPrivacySettingsActivity> {
    private final InterfaceC83974a<GdprPrivacySettingsViewModel> p0Provider;

    public GdprPrivacySettingsActivity_MembersInjector(InterfaceC83974a<GdprPrivacySettingsViewModel> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<GdprPrivacySettingsActivity> create(InterfaceC83974a<GdprPrivacySettingsViewModel> interfaceC83974a) {
        return new GdprPrivacySettingsActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectSetViewModel(GdprPrivacySettingsActivity gdprPrivacySettingsActivity, GdprPrivacySettingsViewModel gdprPrivacySettingsViewModel) {
        gdprPrivacySettingsActivity.setViewModel(gdprPrivacySettingsViewModel);
    }

    public void injectMembers(GdprPrivacySettingsActivity gdprPrivacySettingsActivity) {
        injectSetViewModel(gdprPrivacySettingsActivity, this.p0Provider.get());
    }
}
