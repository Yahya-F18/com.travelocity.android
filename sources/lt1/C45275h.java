package lt1;

import ge.EgdsInlineLink;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.hn0;
import org.jetbrains.annotations.NotNull;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72105i;

/* compiled from: LinkStyleExtensions.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lge/y4;", "Lkotlin/Function1;", "Lke/s3;", "", "onClick", "Ltc3/b;", "b", "(Lge/y4;Lkotlin/jvm/functions/Function1;)Ltc3/b;", "Ltc3/i;", "d", "(Lge/y4;)Ltc3/i;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt1.h */
/* loaded from: classes18.dex */
public final class C45275h {

    /* compiled from: LinkStyleExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt1.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f181980a;

        static {
            int[] iArr = new int[hn0.values().length];
            try {
                iArr[hn0.f192391g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[hn0.f192392h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[hn0.f192393i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f181980a = iArr;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final EGDSInlineLinks m142992b(@NotNull final EgdsInlineLink egdsInlineLink, @NotNull final Function1<? super UiLinkAction, Unit> onClick) {
        Intrinsics.checkNotNullParameter(egdsInlineLink, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new EGDSInlineLinks("", "", C41062e.m123518e(new EGDSInlineLinkModel(egdsInlineLink.getText(), new Function0() { // from class: lt1.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C45275h.m142993c(onClick, egdsInlineLink);
            }
        })));
    }

    /* renamed from: c */
    public static final Unit m142993c(Function1 function1, EgdsInlineLink egdsInlineLink) {
        function1.invoke(egdsInlineLink.getLinkAction().getUiLinkAction());
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final EnumC72105i m142994d(@NotNull EgdsInlineLink egdsInlineLink) {
        Intrinsics.checkNotNullParameter(egdsInlineLink, "<this>");
        int i14 = a.f181980a[egdsInlineLink.getLinkTextSize().ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC72105i.f289076g : EnumC72105i.f289075f : EnumC72105i.f289076g : EnumC72105i.f289077h;
    }
}
