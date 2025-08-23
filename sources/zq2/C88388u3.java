package zq2;

import androidx.compose.runtime.InterfaceC3048a;
import cr2.C20539a;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.oe3;
import md0.vr0;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import p813zj.ShoppingSortAndFilterAction;
import p813zj.UiToolbar;
import tz2.InterfaceC74590v;

/* compiled from: SortAndFilterToolbar.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a?\u0010\b\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u000e\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lzj/fd;", "toolbar", "Lnd3/x;", "type", "Lkotlin/Function0;", "", "onClearButtonClick", "onCloseButtonClick", "d", "(Lzj/fd;Lnd3/x;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lzj/j8;", "action", "Ltz2/v;", "tracking", "h", "(Lzj/j8;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ltz2/v;)V", "sortAndFilterPrimaryAction", "Lnd3/t;", "i", "(Lzj/j8;)Lnd3/t;", "", "j", "(Lzj/j8;)Z", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq2.u3 */
/* loaded from: classes2.dex */
public final class C88388u3 {

    /* compiled from: SortAndFilterToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq2.u3$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f365803a;

        static {
            int[] iArr = new int[oe3.values().length];
            try {
                iArr[oe3.f197020g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[oe3.f197022i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f365803a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b5  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278095d(final p813zj.UiToolbar r25, nd3.EnumC54975x r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88388u3.m278095d(zj.fd, nd3.x, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m278096e(ShoppingSortAndFilterAction shoppingSortAndFilterAction, Function0 function0, Function0 function02, InterfaceC74590v interfaceC74590v) {
        m278099h(shoppingSortAndFilterAction, function0, function02, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m278097f(ShoppingSortAndFilterAction shoppingSortAndFilterAction, Function0 function0, Function0 function02, InterfaceC74590v interfaceC74590v) {
        m278099h(shoppingSortAndFilterAction, function0, function02, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m278098g(UiToolbar uiToolbar, EnumC54975x enumC54975x, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278095d(uiToolbar, enumC54975x, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m278099h(ShoppingSortAndFilterAction shoppingSortAndFilterAction, Function0<Unit> function0, Function0<Unit> function02, InterfaceC74590v interfaceC74590v) {
        ShoppingSortAndFilterAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        String rawValue;
        if (shoppingSortAndFilterAction != null && (analytics = shoppingSortAndFilterAction.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            String referrerId = clientSideAnalytics.getReferrerId();
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            if (eventType == null || (rawValue = eventType.getRawValue()) == null) {
                rawValue = vr0.f205000g.getRawValue();
            }
            interfaceC74590v.trackEvent(referrerId, linkName, rawValue, C20539a.m59950a(shoppingSortAndFilterAction.getAnalytics().getUisPrimeMessages().m275781a()));
        }
        oe3 actionType = shoppingSortAndFilterAction != null ? shoppingSortAndFilterAction.getActionType() : null;
        int i14 = actionType == null ? -1 : a.f365803a[actionType.ordinal()];
        if (i14 == 1) {
            function0.invoke();
        } else {
            if (i14 != 2) {
                return;
            }
            function02.invoke();
        }
    }

    /* renamed from: i */
    public static final EnumC54971t m278100i(ShoppingSortAndFilterAction shoppingSortAndFilterAction) {
        return m278101j(shoppingSortAndFilterAction) ? EnumC54971t.f217476f : EnumC54971t.f217475e;
    }

    /* renamed from: j */
    public static final boolean m278101j(ShoppingSortAndFilterAction shoppingSortAndFilterAction) {
        return (shoppingSortAndFilterAction != null ? shoppingSortAndFilterAction.getActionType() : null) == oe3.f197022i;
    }
}
