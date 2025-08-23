package z82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;

/* compiled from: InsurtechShoppingCardModel.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\r\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lz82/a;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "insurtechShoppingCardHeading", "Llq/fi;", "Llq/fi;", "()Llq/fi;", "d", "(Llq/fi;)V", "insurtechShoppingCardImage", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z82.a */
/* loaded from: classes19.dex */
public final class C86928a {

    /* renamed from: c, reason: from kotlin metadata */
    public static UIGraphicFragment insurtechShoppingCardImage;

    /* renamed from: a */
    @NotNull
    public static final C86928a f358936a = new C86928a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static String insurtechShoppingCardHeading = "";

    /* renamed from: d */
    public static final int f358939d = 8;

    @NotNull
    /* renamed from: a */
    public final String m272772a() {
        return insurtechShoppingCardHeading;
    }

    /* renamed from: b */
    public final UIGraphicFragment m272773b() {
        return insurtechShoppingCardImage;
    }

    /* renamed from: c */
    public final void m272774c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        insurtechShoppingCardHeading = str;
    }

    /* renamed from: d */
    public final void m272775d(UIGraphicFragment uIGraphicFragment) {
        insurtechShoppingCardImage = uIGraphicFragment;
    }
}
