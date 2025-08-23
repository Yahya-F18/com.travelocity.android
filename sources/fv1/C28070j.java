package fv1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import dt1.EnumC23119b;
import du3.C23268a;
import dv1.C23279c;
import dv1.C23286j;
import eu1.EnumC25704c;
import ge.EgdsExpandoPeekFragment;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lv1.CreditCardPlainTextData;
import nu1.TextInputFieldState;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p699wb.CreditCardApplicationPrefillScreenQuery;
import re.CreditCardExpandoPeek;
import ru1.C66006c0;
import rv1.C66082b;
import xv3.InterfaceC84103o0;

/* compiled from: ApplicationPrefillForm.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001ag\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aE\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010\u001d\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!²\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "title", "", "Llv1/a;", "descriptions", "Lwb/s$i;", "descriptionExpando", "Lnu1/b;", "phoneNumberInputState", "ssnLastFourInputState", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", "Lrv1/b;", "viewModel", "j", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/List;Lwb/s$i;Lnu1/b;Lnu1/b;Lkotlin/jvm/functions/Function1;Lrv1/b;Landroidx/compose/runtime/a;II)V", "expando", "Lkotlin/Function0;", "onShowMoreClick", "o", "(Landroidx/compose/ui/Modifier;Lwb/s$i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lre/ko$a;", "content", "", "visibleItems", "u", "(Ljava/util/List;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "isExpanded", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fv1.j */
/* loaded from: classes18.dex */
public final class C28070j {

    /* compiled from: ApplicationPrefillForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.ApplicationPrefillFormKt$ApplicationPrefillForm$1$1", m123675f = "ApplicationPrefillForm.kt", m123676l = {58}, m123677m = "invokeSuspend")
    /* renamed from: fv1.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f104102d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q f104103e;

        /* renamed from: f */
        public final /* synthetic */ C66082b f104104f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f104105g;

        /* renamed from: h */
        public final /* synthetic */ C3143y f104106h;

        /* compiled from: ApplicationPrefillForm.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.ApplicationPrefillFormKt$ApplicationPrefillForm$1$1$1", m123675f = "ApplicationPrefillForm.kt", m123676l = {59}, m123677m = "invokeSuspend")
        /* renamed from: fv1.j$a$a, reason: collision with other inner class name */
        public static final class C89703a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f104107d;

            /* renamed from: e */
            public final /* synthetic */ C66082b f104108e;

            /* renamed from: f */
            public final /* synthetic */ C3143y f104109f;

            /* renamed from: g */
            public final /* synthetic */ C3143y f104110g;

            /* compiled from: ApplicationPrefillForm.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Leu1/c;", "target", "", "<anonymous>", "(Leu1/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.ApplicationPrefillFormKt$ApplicationPrefillForm$1$1$1$1", m123675f = "ApplicationPrefillForm.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: fv1.j$a$a$a, reason: collision with other inner class name */
            public static final class C89704a extends SuspendLambda implements Function2<EnumC25704c, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f104111d;

                /* renamed from: e */
                public /* synthetic */ Object f104112e;

                /* renamed from: f */
                public final /* synthetic */ C3143y f104113f;

                /* renamed from: g */
                public final /* synthetic */ C3143y f104114g;

                /* compiled from: ApplicationPrefillForm.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                /* renamed from: fv1.j$a$a$a$a, reason: collision with other inner class name */
                public /* synthetic */ class C89705a {

                    /* renamed from: a */
                    public static final /* synthetic */ int[] f104115a;

                    static {
                        int[] iArr = new int[EnumC25704c.values().length];
                        try {
                            iArr[EnumC25704c.f92925d.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[EnumC25704c.f92926e.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        f104115a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89704a(C3143y c3143y, C3143y c3143y2, Continuation<? super C89704a> continuation) {
                    super(2, continuation);
                    this.f104113f = c3143y;
                    this.f104114g = c3143y2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C89704a c89704a = new C89704a(this.f104113f, this.f104114g, continuation);
                    c89704a.f104112e = obj;
                    return c89704a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f104111d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    int i14 = C89705a.f104115a[((EnumC25704c) this.f104112e).ordinal()];
                    if (i14 == 1) {
                        this.f104113f.m13095g();
                    } else {
                        if (i14 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.f104114g.m13095g();
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(EnumC25704c enumC25704c, Continuation<? super Unit> continuation) {
                    return ((C89704a) create(enumC25704c, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89703a(C66082b c66082b, C3143y c3143y, C3143y c3143y2, Continuation<? super C89703a> continuation) {
                super(2, continuation);
                this.f104108e = c66082b;
                this.f104109f = c3143y;
                this.f104110g = c3143y2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89703a(this.f104108e, this.f104109f, this.f104110g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f104107d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5605i0<EnumC25704c> interfaceC5605i0M207288G3 = this.f104108e.m207288G3();
                    C89704a c89704a = new C89704a(this.f104109f, this.f104110g, null);
                    this.f104107d = 1;
                    if (C5608k.m25696k(interfaceC5605i0M207288G3, c89704a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89703a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4126q abstractC4126q, C66082b c66082b, C3143y c3143y, C3143y c3143y2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f104103e = abstractC4126q;
            this.f104104f = c66082b;
            this.f104105g = c3143y;
            this.f104106h = c3143y2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f104103e, this.f104104f, this.f104105g, this.f104106h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f104102d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q abstractC4126q = this.f104103e;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                C89703a c89703a = new C89703a(this.f104104f, this.f104105g, this.f104106h, null);
                this.f104102d = 1;
                if (C4124p0.m18741a(abstractC4126q, bVar, c89703a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ApplicationPrefillForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fv1.j$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardApplicationPrefillScreenQuery.PhoneNumberDescriptionExpando f104116d;

        /* renamed from: e */
        public final /* synthetic */ EgdsExpandoPeekFragment f104117e;

        /* renamed from: f */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f104118f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CreditCardApplicationPrefillScreenQuery.PhoneNumberDescriptionExpando phoneNumberDescriptionExpando, EgdsExpandoPeekFragment egdsExpandoPeekFragment, Function1<? super UiLinkAction, Unit> function1) {
            this.f104116d = phoneNumberDescriptionExpando;
            this.f104117e = egdsExpandoPeekFragment;
            this.f104118f = function1;
        }

        /* renamed from: a */
        public final void m83594a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-518630044, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.DescriptionExpando.<anonymous>.<anonymous> (ApplicationPrefillForm.kt:141)");
            }
            List<CreditCardExpandoPeek.Content> listM201313a = this.f104116d.getCreditCardExpandoPeek().m201313a();
            Integer items = this.f104117e.getItems();
            C28070j.m83589u(listM201313a, Integer.valueOf(items != null ? items.intValue() : 0), this.f104118f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m83594a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ApplicationPrefillForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fv1.j$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardApplicationPrefillScreenQuery.PhoneNumberDescriptionExpando f104119d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f104120e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(CreditCardApplicationPrefillScreenQuery.PhoneNumberDescriptionExpando phoneNumberDescriptionExpando, Function1<? super UiLinkAction, Unit> function1) {
            this.f104119d = phoneNumberDescriptionExpando;
            this.f104120e = function1;
        }

        /* renamed from: a */
        public final void m83595a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1975043099, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.DescriptionExpando.<anonymous>.<anonymous> (ApplicationPrefillForm.kt:148)");
            }
            C28070j.m83589u(this.f104119d.getCreditCardExpandoPeek().m201313a(), null, this.f104120e, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m83595a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m83578j(Modifier modifier, @NotNull final String title, @NotNull final List<CreditCardPlainTextData> descriptions, @NotNull final CreditCardApplicationPrefillScreenQuery.PhoneNumberDescriptionExpando descriptionExpando, final TextInputFieldState textInputFieldState, final TextInputFieldState textInputFieldState2, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, @NotNull C66082b viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Object aVar;
        Unit unit;
        int i17;
        C3143y c3143y;
        Modifier modifier3;
        final C66082b c66082b;
        C3143y c3143y2;
        InterfaceC3048a interfaceC3048a2;
        Modifier modifier4;
        int i18;
        final C66082b c66082b2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
        Intrinsics.checkNotNullParameter(descriptionExpando, "descriptionExpando");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-242507650);
        int i19 = i15 & 1;
        if (i19 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(title) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(descriptions) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(descriptionExpando) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(textInputFieldState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(textInputFieldState2) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 128) != 0) {
            i16 |= 12582912;
        } else if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 8388608 : 4194304;
        }
        if ((4793491 & i16) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c66082b2 = viewModel;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier5 = i19 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-242507650, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.ApplicationPrefillForm (ApplicationPrefillForm.kt:51)");
            }
            interfaceC3048aMo12172C.mo12271u(-1093639172);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y3 = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1093637060);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C3143y c3143y4 = (C3143y) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC4126q lifecycle = ((InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1093632963);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lifecycle) | interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                unit = unit2;
                i17 = i16;
                c3143y = c3143y3;
                modifier3 = modifier5;
                aVar = new a(lifecycle, viewModel, c3143y, c3143y4, null);
                c66082b = viewModel;
                c3143y2 = c3143y4;
                interfaceC3048aMo12172C.mo12187I(aVar);
            } else {
                modifier3 = modifier5;
                c3143y2 = c3143y4;
                c66082b = viewModel;
                aVar = objMo12199O3;
                i17 = i16;
                c3143y = c3143y3;
                unit = unit2;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) aVar, interfaceC3048aMo12172C, 6);
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "applicationPrefillForm");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            int i24 = i17;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            C23286j.m68233b(C1998d1.m7352o(companion3, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i25), 7, null), title, interfaceC3048aMo12172C, i24 & 112, 0);
            C23279c.m68221c(C1998d1.m7352o(companion3, 0.0f, 0.0f, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i25), 7, null), descriptions, interfaceC3048aMo12172C, (i24 >> 3) & 112, 0);
            interfaceC3048aMo12172C.mo12271u(1293500655);
            if (textInputFieldState == null) {
                modifier4 = modifier3;
                i18 = i25;
                c66082b2 = c66082b;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i25), 7, null);
                interfaceC3048aMo12172C.mo12271u(1699308138);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c66082b);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: fv1.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28070j.m83580l(c66082b);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                Function0 function0 = (Function0) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                modifier4 = modifier3;
                i18 = i25;
                c66082b2 = viewModel;
                C66006c0.m207117h(modifierM7352o, textInputFieldState, null, c3143y, function0, null, interfaceC3048a2, 3072, 36);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7352o2 = C1998d1.m7352o(companion3, 0.0f, 0.0f, 0.0f, c18518c.m48152F5(interfaceC3048a2, i18), 7, null);
            interfaceC3048a2.mo12271u(1293518975);
            boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(c66082b2);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: fv1.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28070j.m83581m(c66082b2);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            m83583o(modifierM7352o2, descriptionExpando, onLinkClick, (Function0) objMo12199O5, interfaceC3048a2, ((i24 >> 12) & 896) | ((i24 >> 6) & 112), 0);
            interfaceC3048a2.mo12271u(1293523692);
            if (textInputFieldState2 != null) {
                Modifier modifierM7352o3 = C1998d1.m7352o(companion3, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a2, i18), 7, null);
                interfaceC3048a2.mo12271u(1699331175);
                boolean zMo12203Q4 = interfaceC3048a2.mo12203Q(c66082b2);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (zMo12203Q4 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: fv1.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28070j.m83579k(c66082b2);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O6);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C66006c0.m207117h(modifierM7352o3, textInputFieldState2, null, c3143y2, (Function0) objMo12199O6, null, interfaceC3048a3, 3072, 36);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C66082b c66082b3 = c66082b2;
            final Modifier modifier6 = modifier2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fv1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28070j.m83582n(modifier6, title, descriptions, descriptionExpando, textInputFieldState, textInputFieldState2, onLinkClick, c66082b3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m83579k(C66082b c66082b) {
        c66082b.m191100x3(EnumC23119b.f80535i);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m83580l(C66082b c66082b) {
        c66082b.m191100x3(EnumC23119b.f80530d);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m83581m(C66082b c66082b) {
        c66082b.m191100x3(EnumC23119b.f80533g);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m83582n(Modifier modifier, String str, List list, CreditCardApplicationPrefillScreenQuery.PhoneNumberDescriptionExpando phoneNumberDescriptionExpando, TextInputFieldState textInputFieldState, TextInputFieldState textInputFieldState2, Function1 function1, C66082b c66082b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83578j(modifier, str, list, phoneNumberDescriptionExpando, textInputFieldState, textInputFieldState2, function1, c66082b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m83583o(androidx.compose.p019ui.Modifier r22, final p699wb.CreditCardApplicationPrefillScreenQuery.PhoneNumberDescriptionExpando r23, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fv1.C28070j.m83583o(androidx.compose.ui.Modifier, wb.s$i, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m83584p() {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final boolean m83585q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final void m83586r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final Unit m83587s(Function0 function0, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        if (!m83585q(interfaceC53449i1)) {
            function0.invoke();
        }
        m83586r(interfaceC53449i1, !m83585q(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m83588t(Modifier modifier, CreditCardApplicationPrefillScreenQuery.PhoneNumberDescriptionExpando phoneNumberDescriptionExpando, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83583o(modifier, phoneNumberDescriptionExpando, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m83589u(final java.util.List<re.CreditCardExpandoPeek.Content> r24, java.lang.Integer r25, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fv1.C28070j.m83589u(java.util.List, java.lang.Integer, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m83590v(Function1 function1, AbstractC9070a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC9070a.a) {
            function1.invoke(((AbstractC9070a.a) it).getLink());
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m83591w(List list, Integer num, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83589u(list, num, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
