package q72;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpCenterVAInputParams.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\nR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lq72/a;", "", "", CancelUrlParams.intent, "payload", TextNodeElement.JSON_PROPERTY_TEXT, "messageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getIntent", "b", "getPayload", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getText", "d", "getMessageType", "setMessageType", "(Ljava/lang/String;)V", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q72.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class HelpCenterVAInputParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String intent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String payload;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public String messageType;

    public HelpCenterVAInputParams(@NotNull String intent, @NotNull String payload, String str, String str2) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.intent = intent;
        this.payload = payload;
        this.text = str;
        this.messageType = str2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpCenterVAInputParams)) {
            return false;
        }
        HelpCenterVAInputParams helpCenterVAInputParams = (HelpCenterVAInputParams) other;
        return Intrinsics.m123810e(this.intent, helpCenterVAInputParams.intent) && Intrinsics.m123810e(this.payload, helpCenterVAInputParams.payload) && Intrinsics.m123810e(this.text, helpCenterVAInputParams.text) && Intrinsics.m123810e(this.messageType, helpCenterVAInputParams.messageType);
    }

    public int hashCode() {
        int iHashCode = ((this.intent.hashCode() * 31) + this.payload.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.messageType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HelpCenterVAInputParams(intent=" + this.intent + ", payload=" + this.payload + ", text=" + this.text + ", messageType=" + this.messageType + ")";
    }

    public /* synthetic */ HelpCenterVAInputParams(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i14 & 8) != 0 ? "POSTBACK" : str4);
    }
}
