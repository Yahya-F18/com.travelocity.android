package gp1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.sn3;
import org.jetbrains.annotations.NotNull;
import vb3.EnumC77615i;
import xc3.EnumC82460d;

/* compiled from: Utility.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lmd0/sn3;", "Lxc3/d;", "b", "(Lmd0/sn3;)Lxc3/d;", "", "Lvb3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvb3/i;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gp1.a */
/* loaded from: classes18.dex */
public final class C30538a {

    /* compiled from: Utility.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gp1.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114040a;

        static {
            int[] iArr = new int[sn3.values().length];
            try {
                iArr[sn3.f200934k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sn3.f200933j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sn3.f200930g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[sn3.f200931h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f114040a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC77615i m91100a(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return Intrinsics.m123810e(lowerCase, "standard") ? EnumC77615i.f316544e : Intrinsics.m123810e(lowerCase, "positive") ? EnumC77615i.f316550k : EnumC77615i.f316544e;
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC82460d m91101b(sn3 sn3Var) {
        int i14 = sn3Var == null ? -1 : a.f114040a[sn3Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? EnumC82460d.f340391e : EnumC82460d.f340395i : EnumC82460d.f340392f : EnumC82460d.f340394h : EnumC82460d.f340393g;
    }
}
