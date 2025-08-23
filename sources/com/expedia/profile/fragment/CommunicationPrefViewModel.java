package com.expedia.profile.fragment;

import androidx.view.AbstractC4086d1;
import com.expedia.profile.communicationpref.ContextInputModel;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.UniversalProfileContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationPrefViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001f¨\u0006\""}, m122960d2 = {"Lcom/expedia/profile/fragment/CommunicationPrefViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "areNotificationsEnabled", "", "setNotificationsEnabled", "(Z)V", "Lmd0/qu4;", "getBrandsListContextInput", "()Lmd0/qu4;", "getChannelListContextInput", "getCategoryFormContextInput", "", "toastValue", "updateToastState", "(Ljava/lang/String;)V", "Lcom/expedia/profile/communicationpref/ContextInputModel;", "contextInputModel", "Lcom/expedia/profile/communicationpref/ContextInputModel;", "getContextInputModel", "()Lcom/expedia/profile/communicationpref/ContextInputModel;", "setContextInputModel", "(Lcom/expedia/profile/communicationpref/ContextInputModel;)V", "Ln0/i1;", "toastState", "Ln0/i1;", "getToastState", "()Ln0/i1;", "setToastState", "(Ln0/i1;)V", "isDeviceNotificationsEnabled", "setDeviceNotificationsEnabled", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CommunicationPrefViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private ContextInputModel contextInputModel = new ContextInputModel(null, null, null, null, null, 31, null);

    @NotNull
    private InterfaceC53449i1<String> toastState = C53493s2.m167623j("", C53493s2.m167625l());

    @NotNull
    private InterfaceC53449i1<Boolean> isDeviceNotificationsEnabled = C53513x2.m167685f(null, null, 2, null);

    @NotNull
    public final UniversalProfileContextInput getBrandsListContextInput() {
        return new UniversalProfileContextInput(null, null, null, null, null, null, null, AbstractC46506w0.INSTANCE.m146518b(this.contextInputModel.getUniversalProfileExperienceType()), null, null, null, null, null, 8063, null);
    }

    @NotNull
    public final UniversalProfileContextInput getCategoryFormContextInput() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new UniversalProfileContextInput(null, null, null, companion.m146518b(this.contextInputModel.getUniversalProfileCommunicationPreferencesCategoryType()), companion.m146518b(this.contextInputModel.getUniversalProfileCommunicationPreferencesFormType()), null, null, companion.m146518b(this.contextInputModel.getUniversalProfileExperienceType()), null, companion.m146518b(this.isDeviceNotificationsEnabled.getValue()), null, null, companion.m146518b(this.contextInputModel.getUniversalProfileSubExperienceType()), 3431, null);
    }

    @NotNull
    public final UniversalProfileContextInput getChannelListContextInput() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new UniversalProfileContextInput(null, null, null, null, null, null, null, companion.m146518b(this.contextInputModel.getUniversalProfileExperienceType()), null, null, null, null, companion.m146518b(this.contextInputModel.getUniversalProfileSubExperienceType()), 3967, null);
    }

    @NotNull
    public final ContextInputModel getContextInputModel() {
        return this.contextInputModel;
    }

    @NotNull
    public final InterfaceC53449i1<String> getToastState() {
        return this.toastState;
    }

    @NotNull
    public final InterfaceC53449i1<Boolean> isDeviceNotificationsEnabled() {
        return this.isDeviceNotificationsEnabled;
    }

    public final void setContextInputModel(@NotNull ContextInputModel contextInputModel) {
        Intrinsics.checkNotNullParameter(contextInputModel, "<set-?>");
        this.contextInputModel = contextInputModel;
    }

    public final void setDeviceNotificationsEnabled(@NotNull InterfaceC53449i1<Boolean> interfaceC53449i1) {
        Intrinsics.checkNotNullParameter(interfaceC53449i1, "<set-?>");
        this.isDeviceNotificationsEnabled = interfaceC53449i1;
    }

    public final void setNotificationsEnabled(boolean areNotificationsEnabled) {
        this.isDeviceNotificationsEnabled.setValue(Boolean.valueOf(areNotificationsEnabled));
    }

    public final void setToastState(@NotNull InterfaceC53449i1<String> interfaceC53449i1) {
        Intrinsics.checkNotNullParameter(interfaceC53449i1, "<set-?>");
        this.toastState = interfaceC53449i1;
    }

    public final void updateToastState(@NotNull String toastValue) {
        Intrinsics.checkNotNullParameter(toastValue, "toastValue");
        this.toastState.setValue(toastValue);
    }
}
