package th3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewInfo;
import bk0.ViewMetadata;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommonUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "pageName", CarConstants.KEY_PAGE_IDENTIFIER, "Lbk0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)Lbk0/d;", "search-entry_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: th3.a */
/* loaded from: classes7.dex */
public final class C72585a {
    @NotNull
    /* renamed from: a */
    public static final ViewMetadata m228698a(@NotNull String pageName, @NotNull String pageIdentifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
        interfaceC3048a.mo12271u(-456857470);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-456857470, i14, -1, "com.experiences.searchentry.general.utils.rememberViewMetadata (CommonUtils.kt:8)");
        }
        interfaceC3048a.mo12271u(-2056427988);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            ViewMetadata viewMetadata = new ViewMetadata(new ViewInfo(pageName, pageIdentifier, C41063f.m123527n()), null, null, null, 14, null);
            interfaceC3048a.mo12187I(viewMetadata);
            objMo12199O = viewMetadata;
        }
        ViewMetadata viewMetadata2 = (ViewMetadata) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return viewMetadata2;
    }
}
