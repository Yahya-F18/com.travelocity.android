package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import pc3.EnumC59867a;
import pc3.EnumC59869c;

/* compiled from: ConversationAttachmentCarousel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: is1.c0 */
/* loaded from: classes18.dex */
public final class C35470c0 {

    /* renamed from: a */
    @NotNull
    public static final C35470c0 f135538a = new C35470c0();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f135539b = C76975c.m241306c(-1327749851, false, a.f135540d);

    /* compiled from: ConversationAttachmentCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: is1.c0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f135540d = new a();

        /* renamed from: a */
        public final void m105964a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1327749851, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.ComposableSingletons$ConversationAttachmentCarouselKt.lambda-1.<anonymous> (ConversationAttachmentCarousel.kt:152)");
            }
            Modifier modifierM6777c = C1882e.m6777c(Modifier.INSTANCE, EnumC59869c.f237993d.m187179b(interfaceC3048a, 6), C2329e.m8723g());
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48107A0 = c18518c.m48107A0(interfaceC3048a, i15);
            EnumC59869c enumC59869c = EnumC59869c.f237997h;
            Modifier modifierM7348k = C1998d1.m7348k(BorderKt.m6643e(modifierM6777c, C1962k.m7183a(fM48107A0, enumC59869c.m187179b(interfaceC3048a, 6)), C2329e.m8723g()), c18518c.m48107A0(interfaceC3048a, i15));
            C18470y.m46501b(C18522g.f60324a.m48569q(interfaceC3048a, C18522g.f60325b), EnumC59867a.f237975f, modifierM7348k, C71330i.m223057b(C9130R.string.remove_attachment, interfaceC3048a, 0), enumC59869c, interfaceC3048a, 24624, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m105964a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m105963a() {
        return f135539b;
    }
}
