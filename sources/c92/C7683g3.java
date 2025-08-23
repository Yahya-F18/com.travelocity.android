package c92;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c92.C7683g3;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import m92.C46448q;
import p390ku.InsurtechDialog;
import p92.C59781c;

/* compiled from: RemoveBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcq1/j;", "bottomSheetDialogHelper", "Lku/h1;", "data", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "", "b", "(Lcq1/j;Lku/h1;Lp92/c;Landroidx/compose/runtime/a;II)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.g3 */
/* loaded from: classes19.dex */
public final class C7683g3 {

    /* compiled from: RemoveBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c92.g3$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechDialog f39477d;

        /* renamed from: e */
        public final /* synthetic */ C59781c f39478e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f39479f;

        public a(InsurtechDialog insurtechDialog, C59781c c59781c, C20475j c20475j) {
            this.f39477d = insurtechDialog;
            this.f39478e = c59781c;
            this.f39479f = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m31890h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m31891g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(143049161, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.RemoveBottomSheet.<anonymous>.<anonymous> (RemoveBottomSheet.kt:23)");
            }
            InsurtechDialog insurtechDialog = this.f39477d;
            C59781c c59781c = this.f39478e;
            interfaceC3048a.mo12271u(-1548820571);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f39479f);
            final C20475j c20475j = this.f39479f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: c92.f3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7683g3.a.m31890h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C46448q.m146298r(insurtechDialog, false, c59781c, (Function0) objMo12199O, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m31891g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31887b(final kotlin.C20475j r16, final p390ku.InsurtechDialog r17, p92.C59781c r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7683g3.m31887b(cq1.j, ku.h1, p92.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m31888c(C20475j c20475j, InsurtechDialog insurtechDialog, C59781c c59781c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31887b(c20475j, insurtechDialog, c59781c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
