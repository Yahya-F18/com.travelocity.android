package ft1;

import cc1.ShowMoreSelected;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.Event;
import dt1.AbstractC23118a;
import dt1.EnumC23119b;
import dw0.CancelApplicationSelected;
import f41.MobileNumberSelected;
import hz0.ExitApplicationSelected;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mc1.SkipPrefillSelected;
import oc1.SsnNumberSelected;
import org.jetbrains.annotations.NotNull;
import qa1.ReturnToApplicationSelected;
import r41.Experience;
import r41.OnekeyCreditCardApplicationPrefillPresented;
import xu0.AgreeAndSendTextSelected;

/* compiled from: OKCCSSaveTimePrefillAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lft1/a;", "", "<init>", "()V", "Ldt1/b;", "eventName", "Lcom/eg/clickstream/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldt1/b;)Lcom/eg/clickstream/Event;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ft1.a */
/* loaded from: classes18.dex */
public final class C28002a {

    /* renamed from: a */
    @NotNull
    public static final C28002a f103803a = new C28002a();

    /* compiled from: OKCCSSaveTimePrefillAnalytics.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ft1.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f103804a;

        static {
            int[] iArr = new int[EnumC23119b.values().length];
            try {
                iArr[EnumC23119b.f80532f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23119b.f80530d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23119b.f80535i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23119b.f80533g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23119b.f80531e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23119b.f80539m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC23119b.f80534h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC23119b.f80536j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC23119b.f80538l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f103804a = iArr;
        }
    }

    /* renamed from: a */
    public final Event m83416a(@NotNull EnumC23119b eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        switch (a.f103804a[eventName.ordinal()]) {
            case 1:
                return new OnekeyCreditCardApplicationPrefillPresented(new r41.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new Experience(AbstractC23118a.d.f80529b.getName(), null, 2, null));
            case 2:
                return new MobileNumberSelected(new f41.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new f41.Experience(AbstractC23118a.d.f80529b.getName(), null, 2, null));
            case 3:
                return new SsnNumberSelected(new oc1.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new oc1.Experience(AbstractC23118a.d.f80529b.getName(), null, 2, null));
            case 4:
                return new ShowMoreSelected(new cc1.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new cc1.Experience(AbstractC23118a.d.f80529b.getName(), null, 2, null));
            case 5:
                return new AgreeAndSendTextSelected(new xu0.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new xu0.Experience(AbstractC23118a.d.f80529b.getName(), null, 2, null));
            case 6:
                return new SkipPrefillSelected(new mc1.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new mc1.Experience(AbstractC23118a.d.f80529b.getName(), null, 2, null));
            case 7:
                return new CancelApplicationSelected(new dw0.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new dw0.Experience(AbstractC23118a.d.f80529b.getName(), null, 2, null));
            case 8:
                return new ExitApplicationSelected(new hz0.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new hz0.Experience(AbstractC23118a.a.f80526b.getName(), null, 2, null));
            case 9:
                return new ReturnToApplicationSelected(new qa1.Event(null, "OKCC Prefill Page", null, null, null, null, null, null, 253, null), new qa1.Experience(AbstractC23118a.a.f80526b.getName(), null, 2, null));
            default:
                return null;
        }
    }
}
