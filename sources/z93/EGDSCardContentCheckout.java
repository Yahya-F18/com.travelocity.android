package z93;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSCardAttributesCheckout.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lz93/e;", "", "", "withContentPadding", "Lz93/f;", "separator", "Lkotlin/Function0;", "", "content", "<init>", "(ZLz93/f;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "Lz93/f;", "()Lz93/f;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: z93.e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSCardContentCheckout {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean withContentPadding;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC86970f separator;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> content;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSCardContentCheckout(boolean z14, @NotNull EnumC86970f separator, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(content, "content");
        this.withContentPadding = z14;
        this.separator = separator;
        this.content = content;
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m272963a() {
        return this.content;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC86970f getSeparator() {
        return this.separator;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getWithContentPadding() {
        return this.withContentPadding;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSCardContentCheckout)) {
            return false;
        }
        EGDSCardContentCheckout eGDSCardContentCheckout = (EGDSCardContentCheckout) other;
        return this.withContentPadding == eGDSCardContentCheckout.withContentPadding && this.separator == eGDSCardContentCheckout.separator && Intrinsics.m123810e(this.content, eGDSCardContentCheckout.content);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.withContentPadding) * 31) + this.separator.hashCode()) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSCardContentCheckout(withContentPadding=" + this.withContentPadding + ", separator=" + this.separator + ", content=" + this.content + ")";
    }

    public /* synthetic */ EGDSCardContentCheckout(boolean z14, EnumC86970f enumC86970f, Function2 function2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, (i14 & 2) != 0 ? EnumC86970f.f359250d : enumC86970f, function2);
    }
}
