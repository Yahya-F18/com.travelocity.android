package xs2;

import a40.TravelContentTextQuery;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c40.EMImageFragment;
import c40.TextClickActions;
import ge.EgdsHeading;
import ge.EgdsSpannableText;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uz2.AbstractC76863d;
import xs2.InterfaceC83952c;
import ys2.C86090h;

/* compiled from: TravelContentExperienceCard.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u000b\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00100\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Luz2/d;", "La40/a$e;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "Lxs2/j;", "style", "Lkotlin/Function1;", "Lxs2/c;", "", "onAction", "d", "(Luz2/d;Landroidx/compose/ui/Modifier;Lxs2/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "La40/a$m;", "data", "", "Lkotlin/Pair;", "", "La40/a$a;", "i", "(La40/a$m;)Ljava/util/List;", "travel-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xs2.g */
/* loaded from: classes2.dex */
public final class C83956g {

    /* compiled from: TravelContentExperienceCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xs2.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TravelContentTextQuery.OnEMRichTextMediaActions f346387d;

        /* renamed from: e */
        public final /* synthetic */ EnumC83959j f346388e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC83952c, Unit> f346389f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TravelContentTextQuery.OnEMRichTextMediaActions onEMRichTextMediaActions, EnumC83959j enumC83959j, Function1<? super InterfaceC83952c, Unit> function1) {
            this.f346387d = onEMRichTextMediaActions;
            this.f346388e = enumC83959j;
            this.f346389f = function1;
        }

        /* renamed from: a */
        public final void m264271a(InterfaceC3048a interfaceC3048a, int i14) {
            List<TravelContentTextQuery.Item> listM652a;
            TravelContentTextQuery.Item item;
            TravelContentTextQuery.Media media;
            TravelContentTextQuery.OnEMImage onEMImage;
            EMImageFragment eMImageFragment;
            List<TravelContentTextQuery.Item> listM652a2;
            TravelContentTextQuery.Item item2;
            TravelContentTextQuery.Media media2;
            TravelContentTextQuery.OnEMImage onEMImage2;
            EMImageFragment eMImageFragment2;
            EgdsSpannableText egdsSpannableText;
            EgdsHeading egdsHeading;
            EgdsHeading egdsHeading2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2007776550, i14, -1, "com.eg.shareduicomponents.travelcontent.editorial.experiencecard.TravelContentExperienceCard.<anonymous>.<anonymous> (TravelContentExperienceCard.kt:74)");
            }
            TravelContentTextQuery.Header header = this.f346387d.getTextComponents().getHeader();
            String description = null;
            String text = (header == null || (egdsHeading2 = header.getEgdsHeading()) == null) ? null : egdsHeading2.getText();
            TravelContentTextQuery.SubHeader subHeader = this.f346387d.getTextComponents().getSubHeader();
            String text2 = (subHeader == null || (egdsHeading = subHeader.getEgdsHeading()) == null) ? null : egdsHeading.getText();
            TravelContentTextQuery.Description description2 = (TravelContentTextQuery.Description) CollectionsKt.firstOrNull(this.f346387d.getTextComponents().m665c());
            String text3 = (description2 == null || (egdsSpannableText = description2.getEgdsSpannableText()) == null) ? null : egdsSpannableText.getText();
            TravelContentTextQuery.MediaAssets mediaAssets = this.f346387d.getMediaAssets();
            String url = (mediaAssets == null || (listM652a2 = mediaAssets.m652a()) == null || (item2 = (TravelContentTextQuery.Item) CollectionsKt.firstOrNull(listM652a2)) == null || (media2 = item2.getMedia()) == null || (onEMImage2 = media2.getOnEMImage()) == null || (eMImageFragment2 = onEMImage2.getEMImageFragment()) == null) ? null : eMImageFragment2.getUrl();
            TravelContentTextQuery.MediaAssets mediaAssets2 = this.f346387d.getMediaAssets();
            if (mediaAssets2 != null && (listM652a = mediaAssets2.m652a()) != null && (item = (TravelContentTextQuery.Item) CollectionsKt.firstOrNull(listM652a)) != null && (media = item.getMedia()) != null && (onEMImage = media.getOnEMImage()) != null && (eMImageFragment = onEMImage.getEMImageFragment()) != null) {
                description = eMImageFragment.getDescription();
            }
            C86090h.m270315c(this.f346388e, C3519q2.m15206a(Modifier.INSTANCE, "TravelContentExperienceCardContent"), text, text2, text3, url, description, C83956g.m264270i(this.f346387d), this.f346389f, interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m264271a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00eb  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m264265d(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<a40.TravelContentTextQuery.Data> r24, androidx.compose.p019ui.Modifier r25, xs2.EnumC83959j r26, kotlin.jvm.functions.Function1<? super xs2.InterfaceC83952c, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xs2.C83956g.m264265d(uz2.d, androidx.compose.ui.Modifier, xs2.j, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m264266e(InterfaceC83952c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m264267f(EnumC83959j enumC83959j, TravelContentTextQuery.OnEMRichTextMediaActions onEMRichTextMediaActions, Function1 function1) {
        List<TravelContentTextQuery.ClickAction> listM657c;
        TravelContentTextQuery.ClickAction clickAction;
        TextClickActions textClickActions;
        TextClickActions.Action action;
        UiLinkAction uiLinkAction;
        if (!enumC83959j.getCardProperties().getWithButtons() && (listM657c = onEMRichTextMediaActions.m657c()) != null && (clickAction = (TravelContentTextQuery.ClickAction) CollectionsKt.firstOrNull(listM657c)) != null && (textClickActions = clickAction.getTextClickActions()) != null && (action = textClickActions.getAction()) != null && (uiLinkAction = action.getUiLinkAction()) != null) {
            function1.invoke(new InterfaceC83952c.CardClicked(uiLinkAction));
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m264268g(AbstractC76863d abstractC76863d, Modifier modifier, EnumC83959j enumC83959j, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m264265d(abstractC76863d, modifier, enumC83959j, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<kotlin.Pair<java.lang.Integer, a40.TravelContentTextQuery.ClickAction>> m264270i(a40.TravelContentTextQuery.OnEMRichTextMediaActions r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L42
            java.util.List r1 = r5.m657c()
            if (r1 == 0) goto L42
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r1.next()
            r3 = r2
            a40.a$a r3 = (a40.TravelContentTextQuery.ClickAction) r3
            if (r3 == 0) goto L2f
            c40.f r3 = r3.getTextClickActions()
            if (r3 == 0) goto L2f
            c40.f$b r3 = r3.getClickActionType()
            if (r3 == 0) goto L2f
            ke.w3 r3 = r3.getUiPrimaryButton()
            goto L30
        L2f:
            r3 = r0
        L30:
            if (r3 == 0) goto Lf
            goto L34
        L33:
            r2 = r0
        L34:
            a40.a$a r2 = (a40.TravelContentTextQuery.ClickAction) r2
            if (r2 == 0) goto L42
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            kotlin.Pair r1 = kotlin.TuplesKt.m122991a(r1, r2)
            goto L43
        L42:
            r1 = r0
        L43:
            if (r5 == 0) goto L84
            java.util.List r2 = r5.m657c()
            if (r2 == 0) goto L84
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L51:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L75
            java.lang.Object r3 = r2.next()
            r4 = r3
            a40.a$a r4 = (a40.TravelContentTextQuery.ClickAction) r4
            if (r4 == 0) goto L71
            c40.f r4 = r4.getTextClickActions()
            if (r4 == 0) goto L71
            c40.f$b r4 = r4.getClickActionType()
            if (r4 == 0) goto L71
            ke.c4 r4 = r4.getUiSecondaryButton()
            goto L72
        L71:
            r4 = r0
        L72:
            if (r4 == 0) goto L51
            goto L76
        L75:
            r3 = r0
        L76:
            a40.a$a r3 = (a40.TravelContentTextQuery.ClickAction) r3
            if (r3 == 0) goto L84
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r2 = kotlin.TuplesKt.m122991a(r2, r3)
            goto L85
        L84:
            r2 = r0
        L85:
            if (r5 == 0) goto Lc5
            java.util.List r5 = r5.m657c()
            if (r5 == 0) goto Lc5
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L93:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto Lb7
            java.lang.Object r3 = r5.next()
            r4 = r3
            a40.a$a r4 = (a40.TravelContentTextQuery.ClickAction) r4
            if (r4 == 0) goto Lb3
            c40.f r4 = r4.getTextClickActions()
            if (r4 == 0) goto Lb3
            c40.f$b r4 = r4.getClickActionType()
            if (r4 == 0) goto Lb3
            ke.d3 r4 = r4.getUITertiaryButton()
            goto Lb4
        Lb3:
            r4 = r0
        Lb4:
            if (r4 == 0) goto L93
            goto Lb8
        Lb7:
            r3 = r0
        Lb8:
            a40.a$a r3 = (a40.TravelContentTextQuery.ClickAction) r3
            if (r3 == 0) goto Lc5
            r5 = 5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.m122991a(r5, r3)
        Lc5:
            kotlin.Pair[] r5 = new kotlin.Pair[]{r1, r2, r0}
            java.util.List r5 = kotlin.collections.C41063f.m123532s(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: xs2.C83956g.m264270i(a40.a$m):java.util.List");
    }
}
