package ye3;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.property_experience.C18506R;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p607t1.C71323b;
import p724x1.C81400d;
import p724x1.SpanStyle;
import ze3.EnumC87178c;
import ze3.SearchHighlightData;
import ze3.SearchHighlightDataItem;

/* compiled from: EGDSTeamSearchHighlight.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lze3/a;", "searchHighlightData", "Landroidx/compose/ui/Modifier;", "modifier", "", "maxLines", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lze3/a;Landroidx/compose/ui/Modifier;ILandroidx/compose/runtime/a;II)V", "components-property-experience_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ye3.a */
/* loaded from: classes9.dex */
public final class C85325a {

    /* compiled from: EGDSTeamSearchHighlight.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ye3.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SearchHighlightData f352112d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f352113e;

        /* renamed from: f */
        public final /* synthetic */ int f352114f;

        /* renamed from: g */
        public final /* synthetic */ int f352115g;

        /* renamed from: h */
        public final /* synthetic */ int f352116h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SearchHighlightData searchHighlightData, Modifier modifier, int i14, int i15, int i16) {
            super(2);
            this.f352112d = searchHighlightData;
            this.f352113e = modifier;
            this.f352114f = i14;
            this.f352115g = i15;
            this.f352116h = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C85325a.m268122a(this.f352112d, this.f352113e, this.f352114f, interfaceC3048a, C53512x1.m167679a(this.f352115g | 1), this.f352116h);
        }
    }

    /* renamed from: a */
    public static final void m268122a(@NotNull SearchHighlightData searchHighlightData, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Intrinsics.checkNotNullParameter(searchHighlightData, "searchHighlightData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(277291713);
        Modifier modifier2 = (i16 & 2) != 0 ? Modifier.INSTANCE : modifier;
        int i17 = (i16 & 4) != 0 ? Integer.MAX_VALUE : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(277291713, i15, -1, "com.expediagroup.egds.components.property_experience.composables.EGDSTeamSearchHighlight (EGDSTeamSearchHighlight.kt:22)");
        }
        interfaceC3048aMo12172C.mo12197N(-264348247);
        C81400d.a aVar = new C81400d.a(0, 1, null);
        for (SearchHighlightDataItem searchHighlightDataItem : searchHighlightData.m273892a()) {
            EnumC87178c type = searchHighlightDataItem.getType();
            if (type == EnumC87178c.f360863e) {
                int iM257456o = aVar.m257456o(new SpanStyle(C71323b.m223039a(C18506R.color.color__neutral__black, interfaceC3048aMo12172C, 0), 0L, null, null, null, null, null, 0L, null, null, null, C71323b.m223039a(C18506R.color.color__accent__6__200, interfaceC3048aMo12172C, 0), null, null, null, null, 63486, null));
                try {
                    String text = searchHighlightDataItem.getText();
                    if (StringsKt.m130339n0(text)) {
                        text = null;
                    }
                    aVar.append(text);
                } finally {
                    aVar.m257453l(iM257456o);
                }
            } else if (type == EnumC87178c.f360862d) {
                String text2 = searchHighlightDataItem.getText();
                if (StringsKt.m130339n0(text2)) {
                    text2 = null;
                }
                aVar.append(text2);
            }
        }
        C81400d c81400dM257458q = aVar.m257458q();
        interfaceC3048aMo12172C.mo12221Z();
        C18465v0.m46469b(c81400dM257458q, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(modifier2, "searchHighlightContent"), C33529t.INSTANCE.m99604b(), i17, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 3072 | ((i15 << 6) & 57344), 32);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new a(searchHighlightData, modifier2, i17, i15, i16));
    }
}
