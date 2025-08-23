package gi2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import xc3.EnumC82460d;

/* compiled from: LodgingProductCardMoreInfoTriggerTheme.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd3/c;", "Lxc3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd3/c;)Lxc3/d;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gi2.a */
/* loaded from: classes19.dex */
public final class C30153a {

    /* compiled from: LodgingProductCardMoreInfoTriggerTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gi2.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f112650a;

        static {
            int[] iArr = new int[EnumC52075c.values().length];
            try {
                iArr[EnumC52075c.f208136g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC52075c.f208137h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC52075c.f208135f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC52075c.f208140k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f112650a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC82460d m89983a(EnumC52075c enumC52075c) {
        int i14 = enumC52075c == null ? -1 : a.f112650a[enumC52075c.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? EnumC82460d.f340391e : EnumC82460d.f340395i : EnumC82460d.f340392f : EnumC82460d.f340394h : EnumC82460d.f340393g;
    }
}
