package com.expedia.bookings.data.sdui.trips;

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

/* compiled from: SDUITripsFullScreenDialog.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ:\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u001aJ\u0010\u0010\"\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u001e¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialog;", "", "", "heading", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCard;", "content", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButton;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButton;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButton;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialog;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButton;", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButton;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialog;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeading", "Ljava/util/List;", "getContent", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButton;", "getCloseButton", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsFullScreenDialog {
    private final SDUITripsCloseDialogButton closeButton;
    private final List<SDUITripsEmbeddedContentCard> content;
    private final String heading;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(SDUITripsEmbeddedContentCard$$serializer.INSTANCE), null};

    /* compiled from: SDUITripsFullScreenDialog.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialog$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialog;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsFullScreenDialog> serializer() {
            return SDUITripsFullScreenDialog$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsFullScreenDialog(int i14, String str, List list, SDUITripsCloseDialogButton sDUITripsCloseDialogButton, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUITripsFullScreenDialog$$serializer.INSTANCE.getDescriptor());
        }
        this.heading = str;
        this.content = list;
        this.closeButton = sDUITripsCloseDialogButton;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsFullScreenDialog copy$default(SDUITripsFullScreenDialog sDUITripsFullScreenDialog, String str, List list, SDUITripsCloseDialogButton sDUITripsCloseDialogButton, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsFullScreenDialog.heading;
        }
        if ((i14 & 2) != 0) {
            list = sDUITripsFullScreenDialog.content;
        }
        if ((i14 & 4) != 0) {
            sDUITripsCloseDialogButton = sDUITripsFullScreenDialog.closeButton;
        }
        return sDUITripsFullScreenDialog.copy(str, list, sDUITripsCloseDialogButton);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsFullScreenDialog self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.heading);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.content);
        output.mo196987z(serialDesc, 2, SDUITripsCloseDialogButton$$serializer.INSTANCE, self.closeButton);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public final List<SDUITripsEmbeddedContentCard> component2() {
        return this.content;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsCloseDialogButton getCloseButton() {
        return this.closeButton;
    }

    @NotNull
    public final SDUITripsFullScreenDialog copy(String heading, List<SDUITripsEmbeddedContentCard> content, SDUITripsCloseDialogButton closeButton) {
        return new SDUITripsFullScreenDialog(heading, content, closeButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsFullScreenDialog)) {
            return false;
        }
        SDUITripsFullScreenDialog sDUITripsFullScreenDialog = (SDUITripsFullScreenDialog) other;
        return Intrinsics.m123810e(this.heading, sDUITripsFullScreenDialog.heading) && Intrinsics.m123810e(this.content, sDUITripsFullScreenDialog.content) && Intrinsics.m123810e(this.closeButton, sDUITripsFullScreenDialog.closeButton);
    }

    public final SDUITripsCloseDialogButton getCloseButton() {
        return this.closeButton;
    }

    public final List<SDUITripsEmbeddedContentCard> getContent() {
        return this.content;
    }

    public final String getHeading() {
        return this.heading;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<SDUITripsEmbeddedContentCard> list = this.content;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        SDUITripsCloseDialogButton sDUITripsCloseDialogButton = this.closeButton;
        return iHashCode2 + (sDUITripsCloseDialogButton != null ? sDUITripsCloseDialogButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsFullScreenDialog(heading=" + this.heading + ", content=" + this.content + ", closeButton=" + this.closeButton + ")";
    }

    public SDUITripsFullScreenDialog(String str, List<SDUITripsEmbeddedContentCard> list, SDUITripsCloseDialogButton sDUITripsCloseDialogButton) {
        this.heading = str;
        this.content = list;
        this.closeButton = sDUITripsCloseDialogButton;
    }
}
