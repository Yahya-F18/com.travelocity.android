package kotlin;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ap2.C5052g;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.C9454R;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import du3.C23268a;
import java.time.LocalDate;
import ke.Date;
import kotlin.C27808y1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p421m1.C45869m0;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import qr1.C62959d;
import qr1.C62963h;
import sb3.IconData;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: SearchToolsUtils.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u000b\u001a\u00020\n*\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0086\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\r\u001a\u00020\n*\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0086\u0004¢\u0006\u0004\b\r\u0010\fJ\u001c\u0010\u000e\u001a\u00020\n*\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0086\u0004¢\u0006\u0004\b\u000e\u0010\fJ\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0017\u001a\u0004\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lto2/s;", "", "<init>", "()V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lsb3/s;", "h", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)Lsb3/s;", "Lke/z;", "date", "", "e", "(Lke/z;Lke/z;)Z", PhoneLaunchActivity.TAG, "g", "Landroidx/compose/ui/Modifier;", "d", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "selectedStartedDate", "selectedEndDate", "", "dateFormat", "template", "b", "(Lke/z;Lke/z;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/res/Resources;", "resources", "startDate", "endDate", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/Resources;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: to2.s */
/* loaded from: classes2.dex */
public final class C73823s {

    /* renamed from: a */
    @NotNull
    public static final C73823s f298277a = new C73823s();

    /* compiled from: SearchToolsUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.SearchToolsUtils$disableSplitMotionEvents$1", m123675f = "SearchToolsUtils.kt", m123676l = {103}, m123677m = "invokeSuspend")
    /* renamed from: to2.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f298278d;

        /* renamed from: e */
        public /* synthetic */ Object f298279e;

        /* compiled from: SearchToolsUtils.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.SearchToolsUtils$disableSplitMotionEvents$1$1", m123675f = "SearchToolsUtils.kt", m123676l = {105}, m123677m = "invokeSuspend")
        /* renamed from: to2.s$a$a, reason: collision with other inner class name */
        public static final class C90160a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f298280d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC45853e0 f298281e;

            /* compiled from: SearchToolsUtils.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.SearchToolsUtils$disableSplitMotionEvents$1$1$1", m123675f = "SearchToolsUtils.kt", m123676l = {107}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: to2.s$a$a$a, reason: collision with other inner class name */
            public static final class C90161a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f298282d;

                /* renamed from: e */
                public /* synthetic */ Object f298283e;

                /* renamed from: f */
                public final /* synthetic */ Ref.LongRef f298284f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90161a(Ref.LongRef longRef, Continuation<? super C90161a> continuation) {
                    super(2, continuation);
                    this.f298284f = longRef;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C90161a c90161a = new C90161a(this.f298284f, continuation);
                    c90161a.f298283e = obj;
                    return c90161a;
                }

                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                    /*
                        r12 = this;
                        java.lang.Object r0 = du3.C23268a.m68194g()
                        int r1 = r12.f298282d
                        r2 = 1
                        if (r1 == 0) goto L1b
                        if (r1 != r2) goto L13
                        java.lang.Object r1 = r12.f298283e
                        m1.c r1 = (p421m1.InterfaceC45848c) r1
                        kotlin.ResultKt.m122984b(r13)
                        goto L30
                    L13:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L1b:
                        kotlin.ResultKt.m122984b(r13)
                        java.lang.Object r13 = r12.f298283e
                        m1.c r13 = (p421m1.InterfaceC45848c) r13
                        r1 = r13
                    L23:
                        m1.o r13 = p421m1.EnumC45872o.Initial
                        r12.f298283e = r1
                        r12.f298282d = r2
                        java.lang.Object r13 = r1.mo144396b0(r13, r12)
                        if (r13 != r0) goto L30
                        return r0
                    L30:
                        m1.m r13 = (p421m1.C45868m) r13
                        java.util.List r13 = r13.m144477c()
                        java.lang.Iterable r13 = (java.lang.Iterable) r13
                        kotlin.jvm.internal.Ref$LongRef r3 = r12.f298284f
                        java.util.Iterator r13 = r13.iterator()
                    L3e:
                        boolean r4 = r13.hasNext()
                        if (r4 == 0) goto L23
                        java.lang.Object r4 = r13.next()
                        m1.x r4 = (p421m1.PointerInputChange) r4
                        boolean r5 = r4.getPressed()
                        r6 = -1
                        if (r5 == 0) goto L5f
                        long r8 = r3.f160327d
                        int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                        if (r5 != 0) goto L5f
                        long r4 = r4.getId()
                        r3.f160327d = r4
                        goto L3e
                    L5f:
                        boolean r5 = r4.getPressed()
                        if (r5 != 0) goto L72
                        long r8 = r3.f160327d
                        long r10 = r4.getId()
                        int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                        if (r5 != 0) goto L72
                        r3.f160327d = r6
                        goto L3e
                    L72:
                        long r8 = r4.getId()
                        long r10 = r3.f160327d
                        int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                        if (r5 == 0) goto L3e
                        int r5 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                        if (r5 == 0) goto L3e
                        r4.m144570a()
                        goto L3e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.C73823s.a.C90160a.C90161a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                    return ((C90161a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90160a(InterfaceC45853e0 interfaceC45853e0, Continuation<? super C90160a> continuation) {
                super(2, continuation);
                this.f298281e = interfaceC45853e0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90160a(this.f298281e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f298280d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Ref.LongRef longRef = new Ref.LongRef();
                    longRef.f160327d = -1L;
                    InterfaceC45853e0 interfaceC45853e0 = this.f298281e;
                    C90161a c90161a = new C90161a(longRef, null);
                    this.f298280d = 1;
                    if (interfaceC45853e0.mo6756F0(c90161a, this) == objM68194g) {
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
                return ((C90160a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(continuation);
            aVar.f298279e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f298278d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C90160a c90160a = new C90160a((InterfaceC45853e0) this.f298279e, null);
                this.f298278d = 1;
                if (C84107p0.m264718e(c90160a, this) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ String m232861c(C73823s c73823s, Date date, Date date2, String str, String str2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = null;
        }
        if ((i14 & 8) != 0) {
            str2 = null;
        }
        return c73823s.m232863b(date, date2, str, str2);
    }

    /* renamed from: a */
    public final String m232862a(@NotNull Resources resources, String startDate, String endDate) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(resources, "resources");
        if ((startDate == null || startDate.length() == 0) && (endDate == null || endDate.length() == 0)) {
            return null;
        }
        if (startDate == null || startDate.length() == 0 || endDate == null || endDate.length() == 0) {
            return startDate == null ? endDate : startDate;
        }
        C27808y1 c27808y1 = new C27808y1();
        String string = resources.getString(C9454R.string.date_range_description_TEMPL);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return c27808y1.m82910a(string, C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate)));
    }

    /* renamed from: b */
    public final String m232863b(Date selectedStartedDate, Date selectedEndDate, String dateFormat, String template) {
        String str;
        String strM130407J;
        C5052g c5052g = new C5052g();
        LocalDate localDateOf = selectedStartedDate != null ? LocalDate.of(selectedStartedDate.getYear(), selectedStartedDate.getMonth(), selectedStartedDate.getDay()) : null;
        LocalDate localDateOf2 = selectedEndDate != null ? LocalDate.of(selectedEndDate.getYear(), selectedEndDate.getMonth(), selectedEndDate.getDay()) : null;
        String strM23922a = c5052g.m23922a(localDateOf, dateFormat);
        String strM23922a2 = c5052g.m23922a(localDateOf2, dateFormat);
        if (strM23922a == null || strM23922a2 == null) {
            return strM23922a;
        }
        if (template == null || (strM130407J = C41405k.m130407J(template, "${startDate}", strM23922a, false, 4, null)) == null) {
            str = strM23922a2;
        } else {
            str = strM23922a2;
            String strM130407J2 = C41405k.m130407J(strM130407J, "${endDate}", str, false, 4, null);
            if (strM130407J2 != null) {
                return strM130407J2;
            }
        }
        return strM23922a + FlightsConstants.MINUS_OPERATOR + str;
    }

    @NotNull
    /* renamed from: d */
    public final Modifier m232864d(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return modifier.then(C45869m0.m144485d(modifier, Unit.f159932a, new a(null)));
    }

    /* renamed from: e */
    public final boolean m232865e(@NotNull Date date, @NotNull Date date2) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(date2, "date");
        return LocalDate.of(date.getYear(), date.getMonth(), date.getDay()).isAfter(LocalDate.of(date2.getYear(), date2.getMonth(), date2.getDay()));
    }

    /* renamed from: f */
    public final boolean m232866f(@NotNull Date date, @NotNull Date date2) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(date2, "date");
        return LocalDate.of(date.getYear(), date.getMonth(), date.getDay()).isBefore(LocalDate.of(date2.getYear(), date2.getMonth(), date2.getDay()));
    }

    /* renamed from: g */
    public final boolean m232867g(@NotNull Date date, @NotNull Date date2) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(date2, "date");
        return LocalDate.of(date.getYear(), date.getMonth(), date.getDay()).isEqual(LocalDate.of(date2.getYear(), date2.getMonth(), date2.getDay()));
    }

    /* renamed from: h */
    public final IconData m232868h(@NotNull Icon icon, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        interfaceC3048a.mo12271u(736606424);
        if (C3049b.m12463J()) {
            C3049b.m12472S(736606424, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.SearchToolsUtils.toEGDSIconData (SearchToolsUtils.kt:47)");
        }
        C62959d c62959dM195969j = C62963h.m195969j(icon, null, null, 3, null);
        Integer numM195972m = C62963h.m195972m(c62959dM195969j.getToken(), null, interfaceC3048a, 0, 1);
        IconData iconData = numM195972m != null ? new IconData(numM195972m.intValue(), c62959dM195969j.getContentDescription(), null, 4, null) : null;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconData;
    }
}
