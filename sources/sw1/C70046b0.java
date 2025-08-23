package sw1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import sw1.AbstractC70070z;
import tm.UniversalProfileDeletePhoneNumberButton;
import tm.UniversalProfileDeletePhoneNumberSheet;

/* compiled from: SettingsBottomSheetViewModel.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\nJ\u0010\u0010\u0016\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u0016\u0010\nJ\u0010\u0010\u0017\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u001a8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010\u001fR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lsw1/b0;", "Landroidx/lifecycle/d1;", "Lsw1/a0;", "", "Lsw1/r;", "deletePhoneNumberSheetViewModel", "<init>", "(Lsw1/r;)V", "", "J", "()V", "Ltm/m6;", "sheet", "q3", "(Ltm/m6;)V", "Ltm/h6$a;", "action", "Lmd0/u40;", "contextInput", "j2", "(Ltm/h6$a;Lmd0/u40;)V", "n2", "a3", "o1", "d", "Lsw1/r;", "Law3/s0;", "Lsw1/z;", "e", "Law3/s0;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "()Law3/s0;", "sheetState", "Lsw1/z$a;", "o3", "deleteMobileNumberSheetState", "Law3/i0;", "", "p3", "()Law3/i0;", "deleteMobileNumberToastMessages", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sw1.b0 */
/* loaded from: classes18.dex */
public final class C70046b0 extends AbstractC4086d1 implements InterfaceC70044a0, InterfaceC70043a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C70062r deletePhoneNumberSheetViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC70070z> sheetState;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sw1.b0$a */
    public static final class a implements InterfaceC5604i<AbstractC70070z> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f280440d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: sw1.b0$a$a, reason: collision with other inner class name */
        public static final class C90139a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f280441d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.SettingsBottomSheetViewModelDelegate$special$$inlined$map$1$2", m123675f = "SettingsBottomSheetViewModel.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: sw1.b0$a$a$a, reason: collision with other inner class name */
            public static final class C90140a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f280442d;

                /* renamed from: e */
                public int f280443e;

                public C90140a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f280442d = obj;
                    this.f280443e |= Integer.MIN_VALUE;
                    return C90139a.this.emit(null, this);
                }
            }

            public C90139a(InterfaceC5606j interfaceC5606j) {
                this.f280441d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof sw1.C70046b0.a.C90139a.C90140a
                    if (r0 == 0) goto L13
                    r0 = r6
                    sw1.b0$a$a$a r0 = (sw1.C70046b0.a.C90139a.C90140a) r0
                    int r1 = r0.f280443e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f280443e = r1
                    goto L18
                L13:
                    sw1.b0$a$a$a r0 = new sw1.b0$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f280442d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f280443e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L46
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f280441d
                    sw1.z$a r5 = (sw1.AbstractC70070z.DeleteMobileNumberBottomSheetState) r5
                    if (r5 == 0) goto L3b
                    goto L3d
                L3b:
                    sw1.z$b r5 = sw1.AbstractC70070z.b.f280579a
                L3d:
                    r0.f280443e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L46
                    return r1
                L46:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: sw1.C70046b0.a.C90139a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i) {
            this.f280440d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC70070z> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f280440d.collect(new C90139a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    public C70046b0(@NotNull C70062r deletePhoneNumberSheetViewModel) {
        Intrinsics.checkNotNullParameter(deletePhoneNumberSheetViewModel, "deletePhoneNumberSheetViewModel");
        this.deletePhoneNumberSheetViewModel = deletePhoneNumberSheetViewModel;
        this.sheetState = C5608k.m25683d0(new a(m218565o3()), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), AbstractC70070z.b.f280579a);
    }

    @Override // sw1.InterfaceC70044a0
    /* renamed from: J */
    public void mo207413J() {
        AbstractC70070z value = mo207415d1().getValue();
        if (value instanceof AbstractC70070z.DeleteMobileNumberBottomSheetState) {
            this.deletePhoneNumberSheetViewModel.m218630r3();
        } else if (!Intrinsics.m123810e(value, AbstractC70070z.b.f280579a)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: a3 */
    public void mo207414a3() {
        this.deletePhoneNumberSheetViewModel.mo207414a3();
    }

    @Override // sw1.InterfaceC70044a0
    @NotNull
    /* renamed from: d1 */
    public InterfaceC5625s0<AbstractC70070z> mo207415d1() {
        return this.sheetState;
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: j2 */
    public void mo207416j2(@NotNull UniversalProfileDeletePhoneNumberButton.Action action, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this.deletePhoneNumberSheetViewModel.mo207416j2(action, contextInput);
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: n2 */
    public void mo207417n2() {
        this.deletePhoneNumberSheetViewModel.mo207417n2();
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: o1 */
    public void mo207418o1() {
        this.deletePhoneNumberSheetViewModel.mo207418o1();
    }

    @NotNull
    /* renamed from: o3 */
    public InterfaceC5625s0<AbstractC70070z.DeleteMobileNumberBottomSheetState> m218565o3() {
        return this.deletePhoneNumberSheetViewModel.m218632u3();
    }

    @NotNull
    /* renamed from: p3 */
    public InterfaceC5605i0<String> m218566p3() {
        return this.deletePhoneNumberSheetViewModel.m218633v3();
    }

    /* renamed from: q3 */
    public void m218567q3(@NotNull UniversalProfileDeletePhoneNumberSheet sheet) {
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        this.deletePhoneNumberSheetViewModel.m218619A3(sheet);
    }
}
