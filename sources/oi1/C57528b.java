package oi1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b22.AbstractC5880b;
import b22.C5886h;
import b22.InterfaceC5881c;
import gh1.C29963a;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ActivitiySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsOverview.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001ag\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\u0010\t\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\b0\u0004H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", "activityId", "Lmd0/v;", "searchCriteria", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "reviewID", "", "onReviewClick", "url", "launchUrl", "b", "(Ljava/lang/String;Lmd0/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oi1.b */
/* loaded from: classes18.dex */
public final class C57528b {

    /* compiled from: LXReviewsOverview.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"oi1/b$a", "Lb22/c;", "Lb22/b;", "action", "", "onAction", "(Lb22/b;)V", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oi1.b$a */
    public static final class a implements InterfaceC5881c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1<AbstractC5880b> f228638a;

        /* renamed from: b */
        public final /* synthetic */ Ref.ObjectRef<String> f228639b;

        /* renamed from: c */
        public final /* synthetic */ Function1<String, Unit> f228640c;

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f228641d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<AbstractC5880b> interfaceC53449i1, Ref.ObjectRef<String> objectRef, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
            this.f228638a = interfaceC53449i1;
            this.f228639b = objectRef;
            this.f228640c = function1;
            this.f228641d = function12;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        @Override // b22.InterfaceC5881c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onAction(b22.AbstractC5880b r9) {
            /*
                r8 = this;
                java.lang.String r0 = "action"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                n0.i1<b22.b> r0 = r8.f228638a
                r0.setValue(r9)
                boolean r0 = r9 instanceof b22.AbstractC5880b.OnButtonClick
                java.lang.String r1 = "0"
                r2 = 0
                if (r0 == 0) goto L29
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r8.f228639b
                b22.b$a r9 = (b22.AbstractC5880b.OnButtonClick) r9
                y12.q r9 = r9.getAction()
                y12.r r9 = r9.getModal()
                if (r9 == 0) goto L25
                java.lang.String r9 = r9.getId()
                if (r9 != 0) goto L26
            L25:
                r9 = r1
            L26:
                r0.f160328d = r9
                goto L63
            L29:
                boolean r0 = r9 instanceof b22.AbstractC5880b.OnLinkClick
                if (r0 == 0) goto L4d
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r8.f228639b
                b22.b$c r9 = (b22.AbstractC5880b.OnLinkClick) r9
                y12.m r9 = r9.getAction()
                y12.p r9 = r9.getData()
                y12.q r9 = r9.getAction()
                y12.r r9 = r9.getModal()
                if (r9 == 0) goto L49
                java.lang.String r9 = r9.getId()
                if (r9 != 0) goto L4a
            L49:
                r9 = r1
            L4a:
                r0.f160328d = r9
                goto L63
            L4d:
                boolean r0 = r9 instanceof b22.AbstractC5880b.OnPopupLinkClick
                if (r0 == 0) goto L63
                b22.b$e r9 = (b22.AbstractC5880b.OnPopupLinkClick) r9
                java.lang.String r9 = r9.getUri()
                if (r9 == 0) goto L5e
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r8.f228641d
                r0.invoke(r9)
            L5e:
                n0.i1<b22.b> r9 = r8.f228638a
                r9.setValue(r2)
            L63:
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r9 = r8.f228639b
                T r9 = r9.f160328d
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                if (r9 == 0) goto Lbe
                boolean r9 = kotlin.text.StringsKt.m130339n0(r9)
                if (r9 == 0) goto L72
                goto Lbe
            L72:
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r9 = r8.f228639b
                T r9 = r9.f160328d
                kotlin.jvm.internal.Intrinsics.m123812g(r9)
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                java.lang.String r0 = "sui-see-all-reviews-dialog"
                r3 = 0
                r4 = 2
                boolean r9 = kotlin.text.StringsKt.m130301U(r9, r0, r3, r4, r2)
                if (r9 != 0) goto L86
                return
            L86:
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r9 = r8.f228639b
                T r9 = r9.f160328d
                kotlin.jvm.internal.Intrinsics.m123812g(r9)
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                java.lang.String r0 = "reviewId="
                boolean r9 = kotlin.text.StringsKt.m130301U(r9, r0, r3, r4, r2)
                if (r9 == 0) goto Lb5
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r9 = r8.f228639b
                T r9 = r9.f160328d
                kotlin.jvm.internal.Intrinsics.m123812g(r9)
                r2 = r9
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.String[] r3 = new java.lang.String[]{r0}
                r6 = 6
                r7 = 0
                r4 = 0
                r5 = 0
                java.util.List r9 = kotlin.text.StringsKt.split$default(r2, r3, r4, r5, r6, r7)
                r0 = 1
                java.lang.Object r9 = kotlin.collections.CollectionsKt.m123365x0(r9, r0)
                r2 = r9
                java.lang.String r2 = (java.lang.String) r2
            Lb5:
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r8 = r8.f228640c
                if (r2 != 0) goto Lba
                goto Lbb
            Lba:
                r1 = r2
            Lbb:
                r8.invoke(r1)
            Lbe:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: oi1.C57528b.a.onAction(b22.b):void");
        }
    }

    /* renamed from: b */
    public static final void m179708b(@NotNull final String activityId, @NotNull final ActivitiySearchCriteriaInput searchCriteria, @NotNull final Function1<? super String, Unit> onReviewClick, @NotNull final Function1<? super String, Unit> launchUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(onReviewClick, "onReviewClick");
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-651944305);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(activityId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(searchCriteria) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onReviewClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(launchUrl) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-651944305, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.review.LXReviewsOverview (LXReviewsOverview.kt:25)");
            }
            interfaceC3048aMo12172C.mo12271u(-489774862);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C5886h.m26539c(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, C5886h.m26544h("vision_reviews", null, C29963a.m89409a(searchCriteria, activityId), null, false, null, null, interfaceC3048a2, 6, 122), new a((InterfaceC53449i1) objMo12199O, new Ref.ObjectRef(), onReviewClick, launchUrl), interfaceC3048a2, 6, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oi1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57528b.m179709c(activityId, searchCriteria, onReviewClick, launchUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m179709c(String str, ActivitiySearchCriteriaInput activitiySearchCriteriaInput, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m179708b(str, activitiySearchCriteriaInput, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
