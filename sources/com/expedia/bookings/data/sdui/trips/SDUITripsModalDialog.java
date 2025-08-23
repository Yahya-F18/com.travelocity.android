package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsModalDialog.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fBO\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010 JJ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001cJ\u0010\u0010%\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010 R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b1\u0010 ¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialog;", "", "", "heading", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonLayout;", "buttonLayout", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;", "content", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;", OTUXParamsKeys.OT_UX_BUTTONS, "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonLayout;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonLayout;Ljava/util/List;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialog;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonLayout;", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonLayout;Ljava/util/List;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialog;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeading", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonLayout;", "getButtonLayout", "Ljava/util/List;", "getContent", "getButtons", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsModalDialog {

    @NotNull
    private final SDUITripsDialogButtonLayout buttonLayout;
    private final List<SDUITripsDialogButton> buttons;
    private final List<SDUITripsContent.TripsEmbeddedContentList> content;
    private final String heading;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, SDUITripsDialogButtonLayout.INSTANCE.serializer(), new C66213f(SDUITripsContent$TripsEmbeddedContentList$$serializer.INSTANCE), new C66213f(SDUITripsDialogButton$$serializer.INSTANCE)};

    /* compiled from: SDUITripsModalDialog.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialog$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialog;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsModalDialog> serializer() {
            return SDUITripsModalDialog$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsModalDialog(int i14, String str, SDUITripsDialogButtonLayout sDUITripsDialogButtonLayout, List list, List list2, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUITripsModalDialog$$serializer.INSTANCE.getDescriptor());
        }
        this.heading = str;
        this.buttonLayout = sDUITripsDialogButtonLayout;
        this.content = list;
        this.buttons = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsModalDialog copy$default(SDUITripsModalDialog sDUITripsModalDialog, String str, SDUITripsDialogButtonLayout sDUITripsDialogButtonLayout, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsModalDialog.heading;
        }
        if ((i14 & 2) != 0) {
            sDUITripsDialogButtonLayout = sDUITripsModalDialog.buttonLayout;
        }
        if ((i14 & 4) != 0) {
            list = sDUITripsModalDialog.content;
        }
        if ((i14 & 8) != 0) {
            list2 = sDUITripsModalDialog.buttons;
        }
        return sDUITripsModalDialog.copy(str, sDUITripsDialogButtonLayout, list, list2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsModalDialog self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.heading);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.buttonLayout);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.content);
        output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.buttons);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUITripsDialogButtonLayout getButtonLayout() {
        return this.buttonLayout;
    }

    public final List<SDUITripsContent.TripsEmbeddedContentList> component3() {
        return this.content;
    }

    public final List<SDUITripsDialogButton> component4() {
        return this.buttons;
    }

    @NotNull
    public final SDUITripsModalDialog copy(String heading, @NotNull SDUITripsDialogButtonLayout buttonLayout, List<SDUITripsContent.TripsEmbeddedContentList> content, List<SDUITripsDialogButton> buttons) {
        Intrinsics.checkNotNullParameter(buttonLayout, "buttonLayout");
        return new SDUITripsModalDialog(heading, buttonLayout, content, buttons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsModalDialog)) {
            return false;
        }
        SDUITripsModalDialog sDUITripsModalDialog = (SDUITripsModalDialog) other;
        return Intrinsics.m123810e(this.heading, sDUITripsModalDialog.heading) && this.buttonLayout == sDUITripsModalDialog.buttonLayout && Intrinsics.m123810e(this.content, sDUITripsModalDialog.content) && Intrinsics.m123810e(this.buttons, sDUITripsModalDialog.buttons);
    }

    @NotNull
    public final SDUITripsDialogButtonLayout getButtonLayout() {
        return this.buttonLayout;
    }

    public final List<SDUITripsDialogButton> getButtons() {
        return this.buttons;
    }

    public final List<SDUITripsContent.TripsEmbeddedContentList> getContent() {
        return this.content;
    }

    public final String getHeading() {
        return this.heading;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.buttonLayout.hashCode()) * 31;
        List<SDUITripsContent.TripsEmbeddedContentList> list = this.content;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<SDUITripsDialogButton> list2 = this.buttons;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsModalDialog(heading=" + this.heading + ", buttonLayout=" + this.buttonLayout + ", content=" + this.content + ", buttons=" + this.buttons + ")";
    }

    public SDUITripsModalDialog(String str, @NotNull SDUITripsDialogButtonLayout buttonLayout, List<SDUITripsContent.TripsEmbeddedContentList> list, List<SDUITripsDialogButton> list2) {
        Intrinsics.checkNotNullParameter(buttonLayout, "buttonLayout");
        this.heading = str;
        this.buttonLayout = buttonLayout;
        this.content = list;
        this.buttons = list2;
    }
}
