package et1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.Event;
import dt1.AbstractC23118a;
import dt1.EnumC23119b;
import dw0.CancelApplicationSelected;
import hz0.ExitApplicationSelected;
import ka1.RequestNewCodeSelected;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mc1.SkipPrefillSelected;
import org.jetbrains.annotations.NotNull;
import q41.OnekeyCreditCardApplicationErrorPresented;
import qa1.ReturnToApplicationSelected;
import rc1.Experience;
import rc1.SubmitCodeSelected;

/* compiled from: OKCCConfirmIdentityPrefillAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Let1/a;", "", "<init>", "()V", "Ldt1/b;", "eventName", "Lcom/eg/clickstream/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldt1/b;)Lcom/eg/clickstream/Event;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: et1.a */
/* loaded from: classes18.dex */
public final class C25618a {

    /* renamed from: a */
    @NotNull
    public static final C25618a f92617a = new C25618a();

    /* compiled from: OKCCConfirmIdentityPrefillAnalytics.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: et1.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f92618a;

        static {
            int[] iArr = new int[EnumC23119b.values().length];
            try {
                iArr[EnumC23119b.f80540n.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23119b.f80539m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23119b.f80534h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23119b.f80537k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23119b.f80536j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23119b.f80538l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC23119b.f80541o.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f92618a = iArr;
        }
    }

    /* renamed from: a */
    public final Event m76176a(@NotNull EnumC23119b eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        switch (a.f92618a[eventName.ordinal()]) {
            case 1:
                return new SubmitCodeSelected(new rc1.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new Experience(AbstractC23118a.b.f80527b.getName(), null, 2, null));
            case 2:
                return new SkipPrefillSelected(new mc1.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new mc1.Experience(AbstractC23118a.b.f80527b.getName(), null, 2, null));
            case 3:
                return new CancelApplicationSelected(new dw0.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new dw0.Experience(AbstractC23118a.b.f80527b.getName(), null, 2, null));
            case 4:
                return new RequestNewCodeSelected(new ka1.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new ka1.Experience(AbstractC23118a.b.f80527b.getName(), null, 2, null));
            case 5:
                return new ExitApplicationSelected(new hz0.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new hz0.Experience(AbstractC23118a.c.f80528b.getName(), null, 2, null));
            case 6:
                return new ReturnToApplicationSelected(new qa1.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new qa1.Experience(AbstractC23118a.c.f80528b.getName(), null, 2, null));
            case 7:
                return new OnekeyCreditCardApplicationErrorPresented(new q41.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new q41.Experience(AbstractC23118a.b.f80527b.getName(), null, 2, null));
            default:
                return null;
        }
    }
}
