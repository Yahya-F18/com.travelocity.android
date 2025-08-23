package vx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.VirtualAgentControlButtonFragment;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0018\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lvx2/j0;", "", "Lre/lg0;", "attach", "", "send", PillElement.JSON_PROPERTY_LABEL, "placeholder", "microphone", "disabledInputPlaceholder", "<init>", "(Lre/lg0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/lg0;", "()Lre/lg0;", "b", "Ljava/lang/String;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.j0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class VacChatFooterData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final VirtualAgentControlButtonFragment attach;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String send;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placeholder;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String microphone;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String disabledInputPlaceholder;

    public VacChatFooterData(VirtualAgentControlButtonFragment virtualAgentControlButtonFragment, @NotNull String send, @NotNull String label, @NotNull String placeholder, @NotNull String microphone, @NotNull String disabledInputPlaceholder) {
        Intrinsics.checkNotNullParameter(send, "send");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(microphone, "microphone");
        Intrinsics.checkNotNullParameter(disabledInputPlaceholder, "disabledInputPlaceholder");
        this.attach = virtualAgentControlButtonFragment;
        this.send = send;
        this.label = label;
        this.placeholder = placeholder;
        this.microphone = microphone;
        this.disabledInputPlaceholder = disabledInputPlaceholder;
    }

    /* renamed from: a, reason: from getter */
    public final VirtualAgentControlButtonFragment getAttach() {
        return this.attach;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDisabledInputPlaceholder() {
        return this.disabledInputPlaceholder;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMicrophone() {
        return this.microphone;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacChatFooterData)) {
            return false;
        }
        VacChatFooterData vacChatFooterData = (VacChatFooterData) other;
        return Intrinsics.m123810e(this.attach, vacChatFooterData.attach) && Intrinsics.m123810e(this.send, vacChatFooterData.send) && Intrinsics.m123810e(this.label, vacChatFooterData.label) && Intrinsics.m123810e(this.placeholder, vacChatFooterData.placeholder) && Intrinsics.m123810e(this.microphone, vacChatFooterData.microphone) && Intrinsics.m123810e(this.disabledInputPlaceholder, vacChatFooterData.disabledInputPlaceholder);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSend() {
        return this.send;
    }

    public int hashCode() {
        VirtualAgentControlButtonFragment virtualAgentControlButtonFragment = this.attach;
        return ((((((((((virtualAgentControlButtonFragment == null ? 0 : virtualAgentControlButtonFragment.hashCode()) * 31) + this.send.hashCode()) * 31) + this.label.hashCode()) * 31) + this.placeholder.hashCode()) * 31) + this.microphone.hashCode()) * 31) + this.disabledInputPlaceholder.hashCode();
    }

    @NotNull
    public String toString() {
        return "VacChatFooterData(attach=" + this.attach + ", send=" + this.send + ", label=" + this.label + ", placeholder=" + this.placeholder + ", microphone=" + this.microphone + ", disabledInputPlaceholder=" + this.disabledInputPlaceholder + ")";
    }
}
