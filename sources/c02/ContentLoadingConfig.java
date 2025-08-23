package c02;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dd3.EnumC21643f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: CommonCardContentSizeConfig.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lc02/d;", "", "Landroidx/compose/ui/Modifier;", "cardLoadingSize", "Ll2/h;", "blockHeight", "Ldd3/f;", "secondLine", "<init>", "(Landroidx/compose/ui/Modifier;FLdd3/f;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/Modifier;", "b", "()Landroidx/compose/ui/Modifier;", "F", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ldd3/f;", "()Ldd3/f;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c02.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ContentLoadingConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier cardLoadingSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float blockHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EnumC21643f secondLine;

    public /* synthetic */ ContentLoadingConfig(Modifier modifier, float f14, EnumC21643f enumC21643f, DefaultConstructorMarker defaultConstructorMarker) {
        this(modifier, f14, enumC21643f);
    }

    /* renamed from: a, reason: from getter */
    public final float getBlockHeight() {
        return this.blockHeight;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Modifier getCardLoadingSize() {
        return this.cardLoadingSize;
    }

    /* renamed from: c, reason: from getter */
    public final EnumC21643f getSecondLine() {
        return this.secondLine;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentLoadingConfig)) {
            return false;
        }
        ContentLoadingConfig contentLoadingConfig = (ContentLoadingConfig) other;
        return Intrinsics.m123810e(this.cardLoadingSize, contentLoadingConfig.cardLoadingSize) && C42759h.m134764r(this.blockHeight, contentLoadingConfig.blockHeight) && this.secondLine == contentLoadingConfig.secondLine;
    }

    public int hashCode() {
        int iHashCode = ((this.cardLoadingSize.hashCode() * 31) + C42759h.m134765t(this.blockHeight)) * 31;
        EnumC21643f enumC21643f = this.secondLine;
        return iHashCode + (enumC21643f == null ? 0 : enumC21643f.hashCode());
    }

    @NotNull
    public String toString() {
        return "ContentLoadingConfig(cardLoadingSize=" + this.cardLoadingSize + ", blockHeight=" + C42759h.m134766u(this.blockHeight) + ", secondLine=" + this.secondLine + ")";
    }

    public ContentLoadingConfig(Modifier cardLoadingSize, float f14, EnumC21643f enumC21643f) {
        Intrinsics.checkNotNullParameter(cardLoadingSize, "cardLoadingSize");
        this.cardLoadingSize = cardLoadingSize;
        this.blockHeight = f14;
        this.secondLine = enumC21643f;
    }

    public /* synthetic */ ContentLoadingConfig(Modifier modifier, float f14, EnumC21643f enumC21643f, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(modifier, f14, (i14 & 4) != 0 ? null : enumC21643f, null);
    }
}
