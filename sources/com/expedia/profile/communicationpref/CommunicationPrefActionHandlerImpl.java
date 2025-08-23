package com.expedia.profile.communicationpref;

import com.expedia.profile.navigation.navigationgraph.Screen;
import com.google.android.libraries.places.api.model.PlaceTypes;
import ew1.InterfaceC25851a;
import ew1.InterfaceC25852b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import md0.ey4;
import md0.u30;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationPrefActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;", "Lew1/b;", "<init>", "()V", "", PlaceTypes.ROUTE, "type", "subExperienceType", "", "handleRoute", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lew1/a;", "action", "handle", "(Lew1/a;)V", "Lcom/expedia/profile/communicationpref/CommunicationPrefDataHandler;", "communicationPrefDataHandler", "Lcom/expedia/profile/communicationpref/CommunicationPrefDataHandler;", "getCommunicationPrefDataHandler", "()Lcom/expedia/profile/communicationpref/CommunicationPrefDataHandler;", "setCommunicationPrefDataHandler", "(Lcom/expedia/profile/communicationpref/CommunicationPrefDataHandler;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CommunicationPrefActionHandlerImpl implements InterfaceC25852b {
    public static final int $stable = 8;

    @NotNull
    private CommunicationPrefDataHandler communicationPrefDataHandler = new CommunicationPrefDataHandler(null, null, null, null, null, 31, null);

    private final void handleRoute(String route, String type, String subExperienceType) {
        if (StringsKt.m130339n0(route)) {
            return;
        }
        if (C41405k.m130413P(route, Screen.ExpediaCategory.INSTANCE.getRoute(), false, 2, null) || C41405k.m130413P(route, Screen.HotelsCategory.INSTANCE.getRoute(), false, 2, null) || C41405k.m130413P(route, Screen.VrboCategory.INSTANCE.getRoute(), false, 2, null)) {
            this.communicationPrefDataHandler.getNavigateRoute().invoke(Screen.Channels.INSTANCE.withArguments$profile_release(type));
        } else {
            this.communicationPrefDataHandler.getNavigateRoute().invoke(Screen.ChannelCategoryForm.INSTANCE.withArguments$profile_release(type, subExperienceType));
        }
    }

    @NotNull
    public final CommunicationPrefDataHandler getCommunicationPrefDataHandler() {
        return this.communicationPrefDataHandler;
    }

    @Override // ew1.InterfaceC25852b
    public void handle(@NotNull InterfaceC25851a action) {
        String rawValue;
        String rawValue2;
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.m123810e(action, InterfaceC25851a.a.f93590a)) {
            this.communicationPrefDataHandler.getBackCallback().invoke();
            return;
        }
        if (!(action instanceof InterfaceC25851a.Redirect)) {
            if (action instanceof InterfaceC25851a.ShowSnackBar) {
                this.communicationPrefDataHandler.getShowSnackBar().invoke(((InterfaceC25851a.ShowSnackBar) action).getToast());
                return;
            } else if (action instanceof InterfaceC25851a.b) {
                this.communicationPrefDataHandler.getBackCallback().invoke();
                return;
            } else {
                if (action instanceof InterfaceC25851a.c) {
                    this.communicationPrefDataHandler.getShowNotificationSettings().invoke();
                    return;
                }
                return;
            }
        }
        InterfaceC25851a.Redirect redirect = (InterfaceC25851a.Redirect) action;
        String route = redirect.getRoute();
        u30 communicationPreferencesOptionsType = redirect.getCommunicationPreferencesOptionsType();
        String str = "";
        if (communicationPreferencesOptionsType == null || (rawValue = communicationPreferencesOptionsType.getRawValue()) == null) {
            rawValue = "";
        }
        ey4 subExperienceType = redirect.getSubExperienceType();
        if (subExperienceType != null && (rawValue2 = subExperienceType.getRawValue()) != null) {
            str = rawValue2;
        }
        handleRoute(route, rawValue, str);
    }

    public final void setCommunicationPrefDataHandler(@NotNull CommunicationPrefDataHandler communicationPrefDataHandler) {
        Intrinsics.checkNotNullParameter(communicationPrefDataHandler, "<set-?>");
        this.communicationPrefDataHandler = communicationPrefDataHandler;
    }
}
