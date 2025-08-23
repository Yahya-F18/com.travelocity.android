package coil.compose;

import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26244f;

/* compiled from: SingletonAsyncImagePainter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aa\u0010\f\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000e"}, m122960d2 = {"", "model", "Lkotlin/Function1;", "Lcoil/compose/AsyncImagePainter$c;", "transform", "", "onState", "Landroidx/compose/ui/layout/l;", "contentScale", "Landroidx/compose/ui/graphics/u0;", "filterQuality", "Lcoil/compose/AsyncImagePainter;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/l;ILandroidx/compose/runtime/a;II)Lcoil/compose/AsyncImagePainter;", "coil-compose-singleton_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: coil.compose.h */
/* loaded from: classes12.dex */
public final class C8509h {
    @NotNull
    /* renamed from: a */
    public static final AsyncImagePainter m34586a(Object obj, Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1, Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function12, InterfaceC3323l interfaceC3323l, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12197N(-1494234083);
        Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1M34538a = (i16 & 2) != 0 ? AsyncImagePainter.INSTANCE.m34538a() : function1;
        Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function13 = (i16 & 4) != 0 ? null : function12;
        InterfaceC3323l interfaceC3323lM14107e = (i16 & 8) != 0 ? InterfaceC3323l.INSTANCE.m14107e() : interfaceC3323l;
        int iM77897b = (i16 & 16) != 0 ? InterfaceC26244f.INSTANCE.m77897b() : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1494234083, i15, -1, "coil.compose.rememberAsyncImagePainter (SingletonAsyncImagePainter.kt:91)");
        }
        int i17 = i15 << 3;
        AsyncImagePainter asyncImagePainterM34558d = C8501a.m34558d(obj, C8505d.m34577c(C8506e.m34579a(), interfaceC3048a, 6), function1M34538a, function13, interfaceC3323lM14107e, iM77897b, interfaceC3048a, (i17 & 896) | 72 | (i17 & 7168) | (57344 & i17) | (i17 & 458752), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return asyncImagePainterM34558d;
    }
}
