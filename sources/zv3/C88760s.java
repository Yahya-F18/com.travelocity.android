package zv3;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xv3.C84095m0;
import zv3.InterfaceC88764w;

/* compiled from: Produce.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzv3/s;", "E", "Lzv3/h;", "Lzv3/t;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "Lzv3/g;", AppsFlyerProperties.CHANNEL, "<init>", "(Lkotlin/coroutines/CoroutineContext;Lzv3/g;)V", "", "value", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Lkotlin/Unit;)V", "", "cause", "", "handled", "Y0", "(Ljava/lang/Throwable;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "isActive", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv3.s */
/* loaded from: classes11.dex */
public final class C88760s<E> extends C88749h<E> implements InterfaceC88761t<E> {
    public C88760s(@NotNull CoroutineContext coroutineContext, @NotNull InterfaceC88748g<E> interfaceC88748g) {
        super(coroutineContext, interfaceC88748g, true, true);
    }

    @Override // xv3.AbstractC84038a
    /* renamed from: Y0 */
    public void mo264411Y0(@NotNull Throwable cause, boolean handled) {
        if (m278924c1().mo136339q(cause) || handled) {
            return;
        }
        C84095m0.m264670a(getContext(), cause);
    }

    @Override // xv3.AbstractC84038a, xv3.C84071g2, xv3.InterfaceC84046b2
    /* renamed from: a */
    public boolean mo264413a() {
        return super.mo264413a();
    }

    @Override // xv3.AbstractC84038a
    /* renamed from: d1, reason: merged with bridge method [inline-methods] */
    public void mo264412Z0(@NotNull Unit value) {
        InterfaceC88764w.a.m278969a(m278924c1(), null, 1, null);
    }

    @Override // zv3.InterfaceC88761t
    /* renamed from: s */
    public /* bridge */ /* synthetic */ InterfaceC88764w mo278968s() {
        return m278923b1();
    }
}
