package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentControlMessageInput.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J°\u0001\u0010\u0015\u001a\u00020\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\b\b\u0002\u0010\u0012\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b%\u0010\"R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b&\u0010\"R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b'\u0010\"R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b(\u0010\"R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b)\u0010\"R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b*\u0010\"R\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010\u0018¨\u0006-"}, m122960d2 = {"Lmd0/u25;", "", "Lma/w0;", "", "Lmd0/w05;", "attachments", "Lmd0/r25;", C20314k.a.f69536h, "Lmd0/t25;", "flags", "", CancelUrlParams.intent, "Lmd0/z25;", "messageTriggerLocation", "Lmd0/a35;", "messageType", "payload", TextNodeElement.JSON_PROPERTY_TEXT, "umid", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;)Lmd0/u25;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "Ljava/lang/String;", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.u25, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class VirtualAgentControlMessageInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<VirtualAgentControlAttachmentDataInput>> attachments;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<VirtualAgentControlMessageAttributesInput> attributes;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<VirtualAgentControlMessageFlagsInput> flags;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> intent;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<z25> messageTriggerLocation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<a35> messageType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> payload;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> text;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String umid;

    /* JADX WARN: Multi-variable type inference failed */
    public VirtualAgentControlMessageInput(@NotNull AbstractC46506w0<? extends List<VirtualAgentControlAttachmentDataInput>> attachments, @NotNull AbstractC46506w0<VirtualAgentControlMessageAttributesInput> attributes, @NotNull AbstractC46506w0<VirtualAgentControlMessageFlagsInput> flags, @NotNull AbstractC46506w0<String> intent, @NotNull AbstractC46506w0<? extends z25> messageTriggerLocation, @NotNull AbstractC46506w0<? extends a35> messageType, @NotNull AbstractC46506w0<String> payload, @NotNull AbstractC46506w0<String> text, @NotNull String umid) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(messageTriggerLocation, "messageTriggerLocation");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(umid, "umid");
        this.attachments = attachments;
        this.attributes = attributes;
        this.flags = flags;
        this.intent = intent;
        this.messageTriggerLocation = messageTriggerLocation;
        this.messageType = messageType;
        this.payload = payload;
        this.text = text;
        this.umid = umid;
    }

    /* renamed from: b */
    public static /* synthetic */ VirtualAgentControlMessageInput m158918b(VirtualAgentControlMessageInput virtualAgentControlMessageInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = virtualAgentControlMessageInput.attachments;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = virtualAgentControlMessageInput.attributes;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = virtualAgentControlMessageInput.flags;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w04 = virtualAgentControlMessageInput.intent;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w05 = virtualAgentControlMessageInput.messageTriggerLocation;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w06 = virtualAgentControlMessageInput.messageType;
        }
        if ((i14 & 64) != 0) {
            abstractC46506w07 = virtualAgentControlMessageInput.payload;
        }
        if ((i14 & 128) != 0) {
            abstractC46506w08 = virtualAgentControlMessageInput.text;
        }
        if ((i14 & 256) != 0) {
            str = virtualAgentControlMessageInput.umid;
        }
        AbstractC46506w0 abstractC46506w09 = abstractC46506w08;
        String str2 = str;
        AbstractC46506w0 abstractC46506w010 = abstractC46506w06;
        AbstractC46506w0 abstractC46506w011 = abstractC46506w07;
        AbstractC46506w0 abstractC46506w012 = abstractC46506w05;
        AbstractC46506w0 abstractC46506w013 = abstractC46506w03;
        return virtualAgentControlMessageInput.m158919a(abstractC46506w0, abstractC46506w02, abstractC46506w013, abstractC46506w04, abstractC46506w012, abstractC46506w010, abstractC46506w011, abstractC46506w09, str2);
    }

    @NotNull
    /* renamed from: a */
    public final VirtualAgentControlMessageInput m158919a(@NotNull AbstractC46506w0<? extends List<VirtualAgentControlAttachmentDataInput>> attachments, @NotNull AbstractC46506w0<VirtualAgentControlMessageAttributesInput> attributes, @NotNull AbstractC46506w0<VirtualAgentControlMessageFlagsInput> flags, @NotNull AbstractC46506w0<String> intent, @NotNull AbstractC46506w0<? extends z25> messageTriggerLocation, @NotNull AbstractC46506w0<? extends a35> messageType, @NotNull AbstractC46506w0<String> payload, @NotNull AbstractC46506w0<String> text, @NotNull String umid) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(messageTriggerLocation, "messageTriggerLocation");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(umid, "umid");
        return new VirtualAgentControlMessageInput(attachments, attributes, flags, intent, messageTriggerLocation, messageType, payload, text, umid);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<VirtualAgentControlAttachmentDataInput>> m158920c() {
        return this.attachments;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<VirtualAgentControlMessageAttributesInput> m158921d() {
        return this.attributes;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<VirtualAgentControlMessageFlagsInput> m158922e() {
        return this.flags;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlMessageInput)) {
            return false;
        }
        VirtualAgentControlMessageInput virtualAgentControlMessageInput = (VirtualAgentControlMessageInput) other;
        return Intrinsics.m123810e(this.attachments, virtualAgentControlMessageInput.attachments) && Intrinsics.m123810e(this.attributes, virtualAgentControlMessageInput.attributes) && Intrinsics.m123810e(this.flags, virtualAgentControlMessageInput.flags) && Intrinsics.m123810e(this.intent, virtualAgentControlMessageInput.intent) && Intrinsics.m123810e(this.messageTriggerLocation, virtualAgentControlMessageInput.messageTriggerLocation) && Intrinsics.m123810e(this.messageType, virtualAgentControlMessageInput.messageType) && Intrinsics.m123810e(this.payload, virtualAgentControlMessageInput.payload) && Intrinsics.m123810e(this.text, virtualAgentControlMessageInput.text) && Intrinsics.m123810e(this.umid, virtualAgentControlMessageInput.umid);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m158923f() {
        return this.intent;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<z25> m158924g() {
        return this.messageTriggerLocation;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<a35> m158925h() {
        return this.messageType;
    }

    public int hashCode() {
        return (((((((((((((((this.attachments.hashCode() * 31) + this.attributes.hashCode()) * 31) + this.flags.hashCode()) * 31) + this.intent.hashCode()) * 31) + this.messageTriggerLocation.hashCode()) * 31) + this.messageType.hashCode()) * 31) + this.payload.hashCode()) * 31) + this.text.hashCode()) * 31) + this.umid.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<String> m158926i() {
        return this.payload;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<String> m158927j() {
        return this.text;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getUmid() {
        return this.umid;
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlMessageInput(attachments=" + this.attachments + ", attributes=" + this.attributes + ", flags=" + this.flags + ", intent=" + this.intent + ", messageTriggerLocation=" + this.messageTriggerLocation + ", messageType=" + this.messageType + ", payload=" + this.payload + ", text=" + this.text + ", umid=" + this.umid + ")";
    }

    public /* synthetic */ VirtualAgentControlMessageInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, str);
    }
}
