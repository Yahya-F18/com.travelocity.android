package androidx.compose.material;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.AbstractC7402n;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p307i2.LineHeightStyle;
import p724x1.TextStyle;

/* compiled from: Typography.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u001a\u0010\u000e\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\" \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lx1/v0;", "Lc2/n;", "default", "d", "(Lx1/v0;Lc2/n;)Lx1/v0;", "Li2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Li2/h;", "getDefaultLineHeightStyle", "()Li2/h;", "DefaultLineHeightStyle", "b", "Lx1/v0;", "()Lx1/v0;", "DefaultTextStyle", "Ln0/u1;", "Landroidx/compose/material/c4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/u1;", "()Ln0/u1;", "LocalTypography", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.d4 */
/* loaded from: classes.dex */
public final class C2729d4 {

    /* renamed from: a */
    @NotNull
    public static final LineHeightStyle f14474a;

    /* renamed from: b */
    @NotNull
    public static final TextStyle f14475b;

    /* renamed from: c */
    @NotNull
    public static final AbstractC53500u1<Typography> f14476c;

    /* compiled from: Typography.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material/c4;", "g", "()Landroidx/compose/material/c4;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.d4$a */
    public static final class a extends Lambda implements Function0<Typography> {

        /* renamed from: d */
        public static final a f14477d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Typography invoke() {
            return new Typography(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }
    }

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.a.INSTANCE.m99497a(), LineHeightStyle.c.INSTANCE.m99509b(), null);
        f14474a = lineHeightStyle;
        f14475b = TextStyle.m257796c(TextStyle.INSTANCE.m257835a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, C2781n0.m11022a(), lineHeightStyle, 0, 0, null, 15204351, null);
        f14476c = C53482q.m167590f(a.f14477d);
    }

    @NotNull
    /* renamed from: b */
    public static final TextStyle m10760b() {
        return f14475b;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC53500u1<Typography> m10761c() {
        return f14476c;
    }

    /* renamed from: d */
    public static final TextStyle m10762d(TextStyle textStyle, AbstractC7402n abstractC7402n) {
        return textStyle.m257818j() != null ? textStyle : TextStyle.m257796c(textStyle, 0L, 0L, null, null, null, abstractC7402n, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null);
    }
}
