package bt2;

import a40.TravelContentTextQuery;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import uz2.EGError;
import zz2.C89025f;

/* compiled from: TravelContentText.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aE\u0010\u000b\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Luz2/d;", "La40/a$e;", "result", "Lbt2/i;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lbt2/a;", "", "onAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luz2/d;Lbt2/i;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "travel-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bt2.d */
/* loaded from: classes2.dex */
public final class C7006d {
    /* renamed from: c */
    public static final void m29872c(@NotNull final AbstractC76863d<TravelContentTextQuery.Data> result, @NotNull EnumC7011i style, Modifier modifier, Function1<? super InterfaceC7003a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final EnumC7011i enumC7011i;
        Function1<? super InterfaceC7003a, Unit> function12;
        Modifier modifier2;
        String string;
        EGError eGError;
        TravelContentTextQuery.Content content;
        final Function1<? super InterfaceC7003a, Unit> function13;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-498728261);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(style) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function13 = function1;
            modifier3 = modifier;
            enumC7011i = style;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier4 = modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(309167203);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: bt2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C7006d.m29873d((InterfaceC7003a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super InterfaceC7003a, Unit> function14 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-498728261, i16, -1, "com.eg.shareduicomponents.travelcontent.editorial.text.TravelContentText (TravelContentText.kt:51)");
            }
            if (result instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(994308781);
                C7010h.m29882h(style, modifier4, interfaceC3048aMo12172C, (i16 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                interfaceC3048aMo12172C.mo12262r();
                enumC7011i = style;
                function12 = function14;
                modifier2 = modifier4;
            } else if (result instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(994434269);
                TravelContentTextQuery.EditorialComponent editorialComponent = ((TravelContentTextQuery.Data) ((AbstractC76863d.Success) result).mo240752a()).getTravelExperienceManagerContent().getEditorialComponent();
                TravelContentTextQuery.OnEMRichTextMediaActions onEMRichTextMediaActions = (editorialComponent == null || (content = editorialComponent.getContent()) == null) ? null : content.getOnEMRichTextMediaActions();
                if (onEMRichTextMediaActions == null) {
                    enumC7011i = style;
                    function12 = function14;
                    modifier2 = modifier4;
                } else {
                    C7013k.m29888b(onEMRichTextMediaActions, style, function14, modifier4, interfaceC3048aMo12172C, (i16 & 112) | ((i16 >> 3) & 896) | ((i16 << 3) & 7168), 0);
                    enumC7011i = style;
                    function12 = function14;
                    modifier2 = modifier4;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                enumC7011i = style;
                function12 = function14;
                modifier2 = modifier4;
                if (!(result instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(309168353);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(994844430);
                AbstractC76863d.Error error = (AbstractC76863d.Error) result;
                List<EGError> listM240754c = error.m240754c();
                if (listM240754c == null || (eGError = (EGError) CollectionsKt.firstOrNull(listM240754c)) == null || (string = eGError.getMessage()) == null) {
                    string = error.getThrowable().toString();
                }
                C89025f.m279683f("TravelContentText", string, null, null, interfaceC3048aMo12172C, 6, 12);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function13 = function12;
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bt2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7006d.m29874e(result, enumC7011i, modifier3, function13, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m29873d(InterfaceC7003a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m29874e(AbstractC76863d abstractC76863d, EnumC7011i enumC7011i, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m29872c(abstractC76863d, enumC7011i, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
