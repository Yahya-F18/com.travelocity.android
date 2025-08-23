package s72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.oq0;
import md0.qq0;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import uc3.AbstractC75455g;
import uc3.AbstractC75457i;

/* compiled from: EGDSTextListExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lmd0/oq0;", "Luc3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/oq0;)Luc3/g;", "Lmd0/qq0;", "Luc3/i;", "b", "(Lmd0/qq0;)Luc3/i;", "Lmd3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/oq0;)Lmd3/c;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s72.d */
/* loaded from: classes19.dex */
public final class C68028d {

    /* compiled from: EGDSTextListExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s72.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f272061a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f272062b;

        static {
            int[] iArr = new int[oq0.values().length];
            try {
                iArr[oq0.f197203h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[oq0.f197205j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[oq0.f197206k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f272061a = iArr;
            int[] iArr2 = new int[qq0.values().length];
            try {
                iArr2[qq0.f198548g.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[qq0.f198549h.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f272062b = iArr2;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC75455g m213497a(oq0 oq0Var) {
        int i14 = oq0Var == null ? -1 : a.f272061a[oq0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? AbstractC75455g.e.f305540a : AbstractC75455g.c.f305538a : AbstractC75455g.b.f305537a : AbstractC75455g.a.f305536a;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC75457i m213498b(qq0 qq0Var) {
        int i14 = qq0Var == null ? -1 : a.f272062b[qq0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? new AbstractC75457i.List3(false, 1, null) : new AbstractC75457i.List2(false, 1, null) : new AbstractC75457i.List1(false, 1, null);
    }

    @NotNull
    /* renamed from: c */
    public static final EnumC52075c m213499c(oq0 oq0Var) {
        AbstractC75455g abstractC75455gM213497a = m213497a(oq0Var);
        return Intrinsics.m123810e(abstractC75455gM213497a, AbstractC75455g.c.f305538a) ? EnumC52075c.f208136g : Intrinsics.m123810e(abstractC75455gM213497a, AbstractC75455g.a.f305536a) ? EnumC52075c.f208135f : Intrinsics.m123810e(abstractC75455gM213497a, AbstractC75455g.b.f305537a) ? EnumC52075c.f208137h : Intrinsics.m123810e(abstractC75455gM213497a, AbstractC75455g.e.f305540a) ? EnumC52075c.f208142m : Intrinsics.m123810e(abstractC75455gM213497a, AbstractC75455g.d.f305539a) ? EnumC52075c.f208143n : EnumC52075c.f208134e;
    }
}
