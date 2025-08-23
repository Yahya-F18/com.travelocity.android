package mt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46494q0;
import md0.aa0;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import xt1.C83970a;
import yt1.InterfaceC86102a;

/* compiled from: RemoteValidationServiceFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m122960d2 = {"Lmt1/c;", "", "Loz2/a;", "commonVMComponent", "<init>", "(Loz2/a;)V", "Lmd0/aa0;", "remoteValidationType", "Lyt1/a;", "Lma/q0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/aa0;)Lyt1/a;", "Loz2/a;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mt1.c */
/* loaded from: classes18.dex */
public final class C53161c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC59117a commonVMComponent;

    /* compiled from: RemoteValidationServiceFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mt1.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f213190a;

        static {
            int[] iArr = new int[aa0.values().length];
            try {
                iArr[aa0.f187707g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f213190a = iArr;
        }
    }

    public C53161c(@NotNull InterfaceC59117a commonVMComponent) {
        Intrinsics.checkNotNullParameter(commonVMComponent, "commonVMComponent");
        this.commonVMComponent = commonVMComponent;
    }

    /* renamed from: a */
    public final InterfaceC86102a<InterfaceC46494q0.a> m166819a(aa0 remoteValidationType) {
        if ((remoteValidationType == null ? -1 : a.f213190a[remoteValidationType.ordinal()]) == 1) {
            return new C83970a(this.commonVMComponent.mo184982c(), this.commonVMComponent.contextInputProvider());
        }
        return null;
    }
}
