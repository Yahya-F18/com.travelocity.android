package ht1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import st1.InterfaceC69668b;
import tz2.InterfaceC74575g;
import ut1.InterfaceC76438a;
import uz2.InterfaceC76873n;

/* compiled from: ApplicationFormCheckPrequalificationRepository.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lht1/c;", "Lut1/a;", "Loz2/a;", "commonVMComponent", "Lst1/b;", "mapper", "<init>", "(Loz2/a;Lst1/b;)V", "", "Liu1/b;", "moduleStateList", "", "acquisitionId", "Law3/i;", "Luz2/d;", "Lwb/v$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loz2/a;", "b", "Lst1/b;", "Ltz2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Lazy;", "e", "()Ltz2/g;", "contextInputProvider", "Luz2/n;", "d", PhoneLaunchActivity.TAG, "()Luz2/n;", "sharedUIRepo", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ht1.c */
/* loaded from: classes18.dex */
public final class C32978c implements InterfaceC76438a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC59117a commonVMComponent;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC69668b mapper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy contextInputProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy sharedUIRepo;

    /* compiled from: ApplicationFormCheckPrequalificationRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.data.repository.applicationform.ApplicationFormCheckPrequalificationRepository", m123675f = "ApplicationFormCheckPrequalificationRepository.kt", m123676l = {32}, m123677m = "checkPrequalification")
    /* renamed from: ht1.c$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f124333d;

        /* renamed from: f */
        public int f124335f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f124333d = obj;
            this.f124335f |= Integer.MIN_VALUE;
            return C32978c.this.mo97824a(null, null, this);
        }
    }

    public C32978c(@NotNull InterfaceC59117a commonVMComponent, @NotNull InterfaceC69668b mapper) {
        Intrinsics.checkNotNullParameter(commonVMComponent, "commonVMComponent");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.commonVMComponent = commonVMComponent;
        this.mapper = mapper;
        this.contextInputProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: ht1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C32978c.m97822d(this.f124327d);
            }
        });
        this.sharedUIRepo = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: ht1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C32978c.m97823g(this.f124328d);
            }
        });
    }

    /* renamed from: d */
    public static final InterfaceC74575g m97822d(C32978c c32978c) {
        return c32978c.commonVMComponent.contextInputProvider();
    }

    /* renamed from: g */
    public static final InterfaceC76873n m97823g(C32978c c32978c) {
        return c32978c.commonVMComponent.mo184982c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ut1.InterfaceC76438a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo97824a(@org.jetbrains.annotations.NotNull java.util.List<iu1.ModuleState> r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<p699wb.CreditCardCheckPrequalificationMutation.Data>>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ht1.C32978c.a
            if (r0 == 0) goto L13
            r0 = r9
            ht1.c$a r0 = (ht1.C32978c.a) r0
            int r1 = r0.f124335f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f124335f = r1
            goto L18
        L13:
            ht1.c$a r0 = new ht1.c$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f124333d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f124335f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r9)
            goto L63
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.m122984b(r9)
            st1.b r9 = r6.mapper
            java.util.List r7 = r9.mo217541a(r7)
            uz2.n r9 = r6.m97826f()
            wb.v r2 = new wb.v
            tz2.g r6 = r6.m97825e()
            md0.u40 r6 = r6.contextInput()
            md0.k80 r4 = new md0.k80
            md0.k70 r5 = new md0.k70
            r5.<init>(r7)
            r4.<init>(r8, r5)
            r2.<init>(r6, r4)
            java.util.List r6 = kotlin.collections.C41063f.m123527n()
            r0.f124335f = r3
            r7 = 0
            java.lang.Object r9 = r9.mo240797c(r2, r6, r7, r0)
            if (r9 != r1) goto L63
            return r1
        L63:
            aw3.i r9 = (aw3.InterfaceC5604i) r9
            xv3.k0 r6 = xv3.C84060e1.m264495b()
            aw3.i r6 = aw3.C5608k.m25663N(r9, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ht1.C32978c.mo97824a(java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e */
    public final InterfaceC74575g m97825e() {
        return (InterfaceC74575g) this.contextInputProvider.getValue();
    }

    /* renamed from: f */
    public final InterfaceC76873n m97826f() {
        return (InterfaceC76873n) this.sharedUIRepo.getValue();
    }
}
