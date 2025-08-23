package bk0;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ViewMetadataProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\r\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\" \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lbk0/d;", Key.METADATA, "Lkotlin/Function0;", "", "content", "d", "(Lbk0/d;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)Lbk0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbk0/d;", "getDefaultViewMetadata", "()Lbk0/d;", "DefaultViewMetadata", "Ln0/u1;", "b", "Ln0/u1;", "getLocalViewMetadata", "()Ln0/u1;", "LocalViewMetadata", "view-metadata_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bk0.g */
/* loaded from: classes17.dex */
public final class C6676g {

    /* renamed from: a */
    @NotNull
    public static final ViewMetadata f35034a = new ViewMetadata(new ViewInfo("", "", C41063f.m123527n()), null, null, null, 14, null);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<ViewMetadata> f35035b = C53482q.m167588d(null, new Function0() { // from class: bk0.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C6676g.m28996c();
        }
    }, 1, null);

    /* compiled from: ViewMetadataProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bk0.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f35036d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f35036d = function2;
        }

        /* renamed from: a */
        public final void m29000a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(300935299, i14, -1, "com.eg.android.core.view_metadata.ViewMetadataProvider.<anonymous> (ViewMetadataProvider.kt:74)");
            }
            this.f35036d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29000a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final ViewMetadata m28996c() {
        return f35034a;
    }

    /* renamed from: d */
    public static final void m28997d(@NotNull final ViewMetadata metadata, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1214270525);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(metadata) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1214270525, i15, -1, "com.eg.android.core.view_metadata.ViewMetadataProvider (ViewMetadataProvider.kt:72)");
            }
            C53482q.m167585a(f35035b.m167645d(metadata), C76975c.m241305b(interfaceC3048aMo12172C, 300935299, true, new a(content)), interfaceC3048aMo12172C, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bk0.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6676g.m28998e(metadata, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m28998e(ViewMetadata viewMetadata, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m28997d(viewMetadata, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final ViewMetadata m28999f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(181914470);
        if (C3049b.m12463J()) {
            C3049b.m12472S(181914470, i14, -1, "com.eg.android.core.view_metadata.useViewMetadata (ViewMetadataProvider.kt:116)");
        }
        ViewMetadata viewMetadata = (ViewMetadata) interfaceC3048a.mo12231e(f35035b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return viewMetadata;
    }
}
