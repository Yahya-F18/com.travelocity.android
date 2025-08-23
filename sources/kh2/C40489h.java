package kh2;

import a03.C0083j;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import az.ReviewFlagMutation;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import java.util.Set;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import sy.ReviewFlag;
import sy.ReviewFlagDialog;
import sy.ReviewItem;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: ReportReview.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u008d\u0001\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\r0\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0015\u001a\u00020\u0002*\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\"\u0010!\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsy/nu$b;", "data", "", "reviewId", "brandType", "Lmd0/u40;", "contextInput", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "launchUrl", GrowthMobileProviderImpl.MESSAGE, "reportSubmitted", "La03/j;", "reportReviewViewModel", "h", "(Landroidx/compose/ui/Modifier;Lsy/nu$b;Ljava/lang/String;Ljava/lang/String;Lmd0/u40;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;La03/j;Landroidx/compose/runtime/a;II)V", "p", "(Lsy/nu$b;)Lsy/nu$b;", "Lsy/jv$t;", "q", "()Lsy/jv$t;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "getTEST_REPORTING", "()Z", "setTEST_REPORTING", "(Z)V", "TEST_REPORTING", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kh2.h */
/* loaded from: classes19.dex */
public final class C40489h {

    /* renamed from: a */
    public static boolean f157518a;

    /* compiled from: ReportReview.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.report.ReportReviewKt$ReportReview$2$1", m123675f = "ReportReview.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: kh2.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f157519d;

        /* renamed from: e */
        public final /* synthetic */ ReviewFlagDialog f157520e;

        /* renamed from: f */
        public final /* synthetic */ Set<String> f157521f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ReviewFlagDialog reviewFlagDialog, Set<String> set, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f157520e = reviewFlagDialog;
            this.f157521f = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f157520e, this.f157521f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f157519d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<ReviewFlagDialog.Option> listM221380b = this.f157520e.getContent().getFlagOptions().m221380b();
            Set<String> set = this.f157521f;
            for (ReviewFlagDialog.Option option : listM221380b) {
                if (option.getIsSelected() && option.getOptionValue() != null) {
                    set.add(option.getOptionValue());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0102  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121544h(androidx.compose.p019ui.Modifier r51, final sy.ReviewFlag.ReviewFlag r52, @org.jetbrains.annotations.NotNull final java.lang.String r53, @org.jetbrains.annotations.NotNull final java.lang.String r54, @org.jetbrains.annotations.NotNull final md0.ContextInput r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r57, a03.C0083j r58, androidx.compose.runtime.InterfaceC3048a r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 1668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kh2.C40489h.m121544h(androidx.compose.ui.Modifier, sy.nu$b, java.lang.String, java.lang.String, md0.u40, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, a03.j, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m121545i(Modifier modifier, ReviewFlag.ReviewFlag reviewFlag, String str, String str2, ContextInput contextInput, Function1 function1, Function1 function12, C0083j c0083j, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121544h(modifier, reviewFlag, str, str2, contextInput, function1, function12, c0083j, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m121546j(Modifier modifier, ReviewFlag.ReviewFlag reviewFlag, String str, String str2, ContextInput contextInput, Function1 function1, Function1 function12, C0083j c0083j, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121544h(modifier, reviewFlag, str, str2, contextInput, function1, function12, c0083j, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m121547k(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m121548l(Set set, ReviewFlagDialog.Option option, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == EnumC78664a.On) {
            set.add(option.getOptionValue());
        } else {
            set.remove(option.getOptionValue());
        }
        interfaceC53449i1.setValue(Boolean.valueOf((set.isEmpty() || ((Boolean) interfaceC53449i12.getValue()).booleanValue()) ? false : true));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m121549m(final InterfaceC53449i1 interfaceC53449i1, final Function1 function1, final ReviewFlag.ReviewFlag reviewFlag, C0083j c0083j, ContextInput contextInput, String str, String str2, Set set) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        if (!f157518a) {
            C0083j.m233s3(c0083j, new ReviewFlagMutation(contextInput, str, str2, CollectionsKt.m123352q1(set)), null, new Function1() { // from class: kh2.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C40489h.m121550n(interfaceC53449i1, function1, reviewFlag, (AbstractC76863d) obj);
                }
            }, 2, null);
            return Unit.f159932a;
        }
        ReviewFlag.ReviewFlagToast reviewFlagToast = reviewFlag.getReviewFlagToast();
        function1.invoke(reviewFlagToast != null ? reviewFlagToast.getValue() : null);
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m121550n(InterfaceC53449i1 interfaceC53449i1, Function1 function1, ReviewFlag.ReviewFlag reviewFlag, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            ReviewFlag.ReviewFlagToast reviewFlagToast = reviewFlag.getReviewFlagToast();
            function1.invoke(reviewFlagToast != null ? reviewFlagToast.getValue() : null);
        } else if (it instanceof AbstractC76863d.Error) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            Toast.makeText((Context) null, ((AbstractC76863d.Error) it).getThrowable().getMessage(), 0).show();
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m121551o(Modifier modifier, ReviewFlag.ReviewFlag reviewFlag, String str, String str2, ContextInput contextInput, Function1 function1, Function1 function12, C0083j c0083j, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121544h(modifier, reviewFlag, str, str2, contextInput, function1, function12, c0083j, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: p */
    public static final ReviewFlag.ReviewFlag m121552p(@NotNull ReviewFlag.ReviewFlag reviewFlag) {
        Intrinsics.checkNotNullParameter(reviewFlag, "<this>");
        return reviewFlag;
    }

    /* renamed from: q */
    public static final ReviewItem.ReviewInteractionSection m121553q() {
        return null;
    }
}
