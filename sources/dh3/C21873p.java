package dh3;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarsTestingTags;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import li2.InterfaceC44046b;
import ug3.InterfaceC75622c;
import yg3.InterfaceC85419a;

/* compiled from: ManagedBanner.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lyg3/a$f;", CarsTestingTags.CHECKBOX_COMPONENT, "Lkotlin/Function1;", "Lug3/c$g;", "", "onManagedBannerAction", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Lyg3/a$f;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "merchandising_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh3.p */
/* loaded from: classes6.dex */
public final class C21873p {

    /* compiled from: ManagedBanner.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"dh3/p$a", "Lli2/b;", "", "uri", "", "onButtonClicked", "(Ljava/lang/String;)V", "onLinkClicked", "", "e", "onError", "(Ljava/lang/Throwable;Landroidx/compose/runtime/a;I)V", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dh3.p$a */
    public static final class a implements InterfaceC44046b {

        /* renamed from: a */
        public final /* synthetic */ Function1<InterfaceC75622c.g, Unit> f75652a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super InterfaceC75622c.g, Unit> function1) {
            this.f75652a = function1;
        }

        @Override // li2.InterfaceC44046b
        public void onButtonClicked(String uri) {
            this.f75652a.invoke(new InterfaceC75622c.g.a(uri));
        }

        @Override // li2.InterfaceC44046b
        public void onError(Throwable e14, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(e14, "e");
            interfaceC3048a.mo12271u(-2052607634);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2052607634, i14, -1, "com.experiences.merchandising.ui.component.ManagedBanner.<no name provided>.onError (ManagedBanner.kt:38)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
        }

        @Override // li2.InterfaceC44046b
        public void onLinkClicked(String uri) {
            this.f75652a.invoke(new InterfaceC75622c.g.b(uri));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64205b(@org.jetbrains.annotations.NotNull final yg3.InterfaceC85419a.ManagedBanner r15, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ug3.InterfaceC75622c.g, kotlin.Unit> r16, androidx.compose.p019ui.Modifier r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            r2 = r16
            r4 = r19
            java.lang.String r0 = "component"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "onManagedBannerAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r0 = -150820630(0xfffffffff702a8ea, float:-2.650096E33)
            r1 = r18
            androidx.compose.runtime.a r12 = r1.mo12172C(r0)
            r1 = r20 & 1
            if (r1 == 0) goto L1e
            r1 = r4 | 6
            goto L2e
        L1e:
            r1 = r4 & 6
            if (r1 != 0) goto L2d
            boolean r1 = r12.mo12268t(r15)
            if (r1 == 0) goto L2a
            r1 = 4
            goto L2b
        L2a:
            r1 = 2
        L2b:
            r1 = r1 | r4
            goto L2e
        L2d:
            r1 = r4
        L2e:
            r3 = r20 & 2
            if (r3 == 0) goto L35
            r1 = r1 | 48
            goto L45
        L35:
            r3 = r4 & 48
            if (r3 != 0) goto L45
            boolean r3 = r12.mo12203Q(r2)
            if (r3 == 0) goto L42
            r3 = 32
            goto L44
        L42:
            r3 = 16
        L44:
            r1 = r1 | r3
        L45:
            r3 = r20 & 4
            if (r3 == 0) goto L4e
            r1 = r1 | 384(0x180, float:5.38E-43)
        L4b:
            r5 = r17
            goto L60
        L4e:
            r5 = r4 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L4b
            r5 = r17
            boolean r6 = r12.mo12268t(r5)
            if (r6 == 0) goto L5d
            r6 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r6 = 128(0x80, float:1.794E-43)
        L5f:
            r1 = r1 | r6
        L60:
            r6 = r1 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L72
            boolean r6 = r12.mo12229d()
            if (r6 != 0) goto L6d
            goto L72
        L6d:
            r12.mo12256p()
        L70:
            r3 = r5
            goto Lb8
        L72:
            if (r3 == 0) goto L77
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            r5 = r3
        L77:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L83
            r3 = -1
            java.lang.String r6 = "com.experiences.merchandising.ui.component.ManagedBanner (ManagedBanner.kt:18)"
            androidx.compose.runtime.C3049b.m12472S(r0, r1, r3, r6)
        L83:
            java.lang.String r6 = r15.getContentTopic()
            s72.s r7 = new s72.s
            java.lang.String r0 = "U"
            java.lang.String r3 = r15.getPageName()
            r8 = 10
            r7.<init>(r8, r0, r3)
            dh3.p$a r10 = new dh3.p$a
            r10.<init>(r2)
            java.lang.String r11 = r15.getPageName()
            int r0 = r1 >> 6
            r0 = r0 & 14
            int r1 = s72.UISPrimePageIdentity.f272094d
            int r1 = r1 << 6
            r13 = r0 | r1
            r14 = 24
            r8 = 0
            r9 = 0
            li2.C44050f.m138465e(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto L70
            androidx.compose.runtime.C3049b.m12471R()
            goto L70
        Lb8:
            n0.i2 r6 = r12.mo12181F()
            if (r6 == 0) goto Lc9
            dh3.o r0 = new dh3.o
            r1 = r15
            r5 = r20
            r0.<init>()
            r6.mo12535a(r0)
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dh3.C21873p.m64205b(yg3.a$f, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m64206c(InterfaceC85419a.ManagedBanner managedBanner, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64205b(managedBanner, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
