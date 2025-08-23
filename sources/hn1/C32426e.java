package hn1;

import dn1.GiftCardFullSheetActionItem;
import dn1.GiftCardSheetData;
import ge.EgdsText;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p737xe.PaymentAction;
import p737xe.PaymentIcon;
import p737xe.PaymentSheet;
import p737xe.PaymentText;
import p737xe.PaymentToolbar;

/* compiled from: GiftCardSheetMapper.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lxe/o1;", "Lkotlin/Function1;", "Lxe/l;", "", "actionHandler", "Ldn1/c;", "d", "(Lxe/o1;Lkotlin/jvm/functions/Function1;)Ldn1/c;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hn1.e */
/* loaded from: classes18.dex */
public final class C32426e {
    @NotNull
    /* renamed from: d */
    public static final GiftCardSheetData m96033d(@NotNull PaymentSheet paymentSheet, @NotNull final Function1<? super PaymentAction, Unit> actionHandler) {
        GiftCardFullSheetActionItem giftCardFullSheetActionItem;
        String text;
        String description;
        Function0 function0;
        EnumC54971t enumC54971t;
        final PaymentIcon paymentIcon;
        final PaymentIcon paymentIcon2;
        PaymentText paymentText;
        PaymentText.EgdsText egdsText;
        EgdsText egdsText2;
        Intrinsics.checkNotNullParameter(paymentSheet, "<this>");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        EnumC54971t enumC54971t2 = EnumC54971t.f217476f;
        Function0 function02 = new Function0() { // from class: hn1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C32426e.m96034e();
            }
        };
        List<PaymentSheet.Header> listM260713c = paymentSheet.m260713c();
        if (listM260713c != null) {
            text = null;
            description = null;
            GiftCardFullSheetActionItem giftCardFullSheetActionItem2 = null;
            for (PaymentSheet.Header header : listM260713c) {
                if (header.getPaymentToolbar() != null) {
                    PaymentToolbar.Title title = header.getPaymentToolbar().getTitle();
                    text = (title == null || (paymentText = title.getPaymentText()) == null || (egdsText = paymentText.getEgdsText()) == null || (egdsText2 = egdsText.getEgdsText()) == null) ? null : egdsText2.getText();
                    PaymentToolbar.LeftIcon leftIcon = header.getPaymentToolbar().getLeftIcon();
                    if (leftIcon != null && (paymentIcon2 = leftIcon.getPaymentIcon()) != null) {
                        enumC54971t2 = Intrinsics.m123810e(paymentIcon2.getIcon().getIcon().getId(), "close") ? EnumC54971t.f217476f : EnumC54971t.f217475e;
                        description = paymentIcon2.getIcon().getIcon().getDescription();
                        function02 = new Function0() { // from class: hn1.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C32426e.m96035f(paymentIcon2, actionHandler);
                            }
                        };
                    }
                    PaymentToolbar.RightIcon rightIcon = header.getPaymentToolbar().getRightIcon();
                    if (rightIcon != null && (paymentIcon = rightIcon.getPaymentIcon()) != null) {
                        giftCardFullSheetActionItem2 = new GiftCardFullSheetActionItem(paymentIcon.getIcon().getIcon().getToken(), new Function0() { // from class: hn1.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C32426e.m96036g(paymentIcon, actionHandler);
                            }
                        }, paymentIcon.getIcon().getIcon().getDescription(), paymentIcon.getIcon().getIcon().getId());
                    }
                }
            }
            giftCardFullSheetActionItem = giftCardFullSheetActionItem2;
            enumC54971t = enumC54971t2;
            function0 = function02;
        } else {
            giftCardFullSheetActionItem = null;
            text = null;
            description = null;
            function0 = function02;
            enumC54971t = enumC54971t2;
        }
        if (text == null) {
            text = "";
        }
        return new GiftCardSheetData(text, enumC54971t, description, giftCardFullSheetActionItem, function0, paymentSheet, false, 64, null);
    }

    /* renamed from: e */
    public static final Unit m96034e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m96035f(PaymentIcon paymentIcon, Function1 function1) {
        PaymentAction paymentAction;
        PaymentIcon.Action action = paymentIcon.getAction();
        if (action != null && (paymentAction = action.getPaymentAction()) != null) {
            function1.invoke(paymentAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m96036g(PaymentIcon paymentIcon, Function1 function1) {
        PaymentAction paymentAction;
        PaymentIcon.Action action = paymentIcon.getAction();
        if (action != null && (paymentAction = action.getPaymentAction()) != null) {
            function1.invoke(paymentAction);
        }
        return Unit.f159932a;
    }
}
