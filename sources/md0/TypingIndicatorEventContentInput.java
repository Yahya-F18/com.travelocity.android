package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypingIndicatorEventContentInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lmd0/iq4;", "", "Lma/w0;", "", "isTyping", "start", "<init>", "(Lma/w0;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "b", "()Lma/w0;", "isTyping$annotations", "()V", "Z", "()Z", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.iq4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TypingIndicatorEventContentInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isTyping;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean start;

    public TypingIndicatorEventContentInput(@NotNull AbstractC46506w0<Boolean> isTyping, boolean z14) {
        Intrinsics.checkNotNullParameter(isTyping, "isTyping");
        this.isTyping = isTyping;
        this.start = z14;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getStart() {
        return this.start;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Boolean> m151747b() {
        return this.isTyping;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypingIndicatorEventContentInput)) {
            return false;
        }
        TypingIndicatorEventContentInput typingIndicatorEventContentInput = (TypingIndicatorEventContentInput) other;
        return Intrinsics.m123810e(this.isTyping, typingIndicatorEventContentInput.isTyping) && this.start == typingIndicatorEventContentInput.start;
    }

    public int hashCode() {
        return (this.isTyping.hashCode() * 31) + Boolean.hashCode(this.start);
    }

    @NotNull
    public String toString() {
        return "TypingIndicatorEventContentInput(isTyping=" + this.isTyping + ", start=" + this.start + ")";
    }

    public /* synthetic */ TypingIndicatorEventContentInput(AbstractC46506w0 abstractC46506w0, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, z14);
    }
}
