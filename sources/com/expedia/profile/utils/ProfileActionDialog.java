package com.expedia.profile.utils;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIButtonType;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expedia.bookings.data.sdui.element.SDUIButton;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.personalinfo.Event;
import com.expedia.profile.personalinfo.EventHandler;
import com.expedia.profile.utils.ProfileActionDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;

/* compiled from: ProfileActionDialogBuilder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/profile/utils/ProfileActionDialog;", "", "<init>", "()V", "Builder", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileActionDialog {
    public static final int $stable = 0;

    @NotNull
    public static final ProfileActionDialog INSTANCE = new ProfileActionDialog();

    /* compiled from: ProfileActionDialogBuilder.kt */
    @Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00002\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/profile/utils/ProfileActionDialog$Builder;", "", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "analyticsLogger", "<init>", "(Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;)V", "", "heading", "(Ljava/lang/String;)Lcom/expedia/profile/utils/ProfileActionDialog$Builder;", "", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "dialogContents", "content", "(Ljava/util/List;)Lcom/expedia/profile/utils/ProfileActionDialog$Builder;", "Lcom/expedia/profile/personalinfo/EventHandler;", "eventHandler", "anchoredViews", "actionButtons", "(Lcom/expedia/profile/personalinfo/EventHandler;Ljava/util/List;)Lcom/expedia/profile/utils/ProfileActionDialog$Builder;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "impressionAnalytics", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;)Lcom/expedia/profile/utils/ProfileActionDialog$Builder;", "Lcom/expedia/bookings/data/sdui/element/SDUIButton;", "sdUIButton", "", "profileApiAction", "(Lcom/expedia/bookings/data/sdui/element/SDUIButton;)V", "Lkotlin/Function0;", "build", "(Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function2;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "Ljava/lang/String;", "dialogContent", "Lmc3/b;", "egdsDialogButtonAttributes", "Ljava/util/List;", "Ln0/i1;", "", "showDialogOneActionTertiary", "Ln0/i1;", "Lmc3/c;", "egdsDialogButtonOrientation", "Lmc3/c;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Builder {
        public static final int $stable = 8;

        @NotNull
        private final ProfileAnalyticsLogger analyticsLogger;
        private String dialogContent;
        private List<EGDSDialogButtonAttributes> egdsDialogButtonAttributes;

        @NotNull
        private EnumC46643c egdsDialogButtonOrientation;
        private String heading;

        @NotNull
        private InterfaceC53449i1<Boolean> showDialogOneActionTertiary;

        public Builder(@NotNull ProfileAnalyticsLogger analyticsLogger) {
            Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
            this.analyticsLogger = analyticsLogger;
            this.showDialogOneActionTertiary = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
            this.egdsDialogButtonOrientation = EnumC46643c.f187443d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit actionButtons$lambda$3$lambda$2(Builder builder, SDUIButton sDUIButton, EventHandler eventHandler) {
            builder.profileApiAction(sDUIButton);
            SDUIAction action = sDUIButton.getAction();
            if (action != null) {
                eventHandler.takeEvent(new Event.SDUIEvent(action));
            }
            return Unit.f159932a;
        }

        @NotNull
        public final Builder actionButtons(@NotNull final EventHandler eventHandler, List<? extends SDUIElement> anchoredViews) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
            if (anchoredViews != null) {
                ArrayList<SDUIButton> arrayList2 = new ArrayList();
                for (Object obj : anchoredViews) {
                    if (obj instanceof SDUIButton) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(C41064g.m123540y(arrayList2, 10));
                for (final SDUIButton sDUIButton : arrayList2) {
                    String primaryText = sDUIButton.getPrimaryText();
                    if (primaryText == null) {
                        primaryText = "";
                    }
                    arrayList.add(new EGDSDialogButtonAttributes(primaryText, sDUIButton.getType() == SDUIButtonType.PRIMARY, new Function0() { // from class: com.expedia.profile.utils.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProfileActionDialog.Builder.actionButtons$lambda$3$lambda$2(this.f54911d, sDUIButton, eventHandler);
                        }
                    }));
                }
            } else {
                arrayList = null;
            }
            this.egdsDialogButtonAttributes = arrayList;
            return this;
        }

        @NotNull
        public final Function2<InterfaceC3048a, Integer, Unit> build(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-329989560);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-329989560, i14, -1, "com.expedia.profile.utils.ProfileActionDialog.Builder.build (ProfileActionDialogBuilder.kt:80)");
            }
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-364689717, true, new ProfileActionDialog$Builder$build$1(this), interfaceC3048a, 54);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return interfaceC76973aM241308e;
        }

        @NotNull
        public final Builder content(List<? extends SDUIElement> dialogContents) {
            String strE0;
            if (dialogContents != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : dialogContents) {
                    if (obj instanceof SDUIProfileElement.SDUIEGDSPlainText) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((SDUIProfileElement.SDUIEGDSPlainText) it.next()).getText());
                }
                strE0 = CollectionsKt.m123302E0(arrayList2, "\n\n", null, null, 0, null, null, 62, null);
            } else {
                strE0 = null;
            }
            this.dialogContent = strE0;
            return this;
        }

        @NotNull
        public final Builder heading(String heading) {
            this.heading = heading;
            return this;
        }

        @NotNull
        public final Builder impressionAnalytics(SDUIImpressionEventTracking impressionAnalytics) {
            this.analyticsLogger.logImpression(impressionAnalytics);
            return this;
        }

        public final void profileApiAction(@NotNull SDUIButton sdUIButton) {
            Intrinsics.checkNotNullParameter(sdUIButton, "sdUIButton");
            SDUIAction action = sdUIButton.getAction();
            this.analyticsLogger.logEvent(action != null ? action.getAnalytics() : null);
            this.showDialogOneActionTertiary.setValue(Boolean.valueOf(!r1.getValue().booleanValue()));
        }
    }

    private ProfileActionDialog() {
    }
}
