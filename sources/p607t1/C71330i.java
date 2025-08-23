package p607t1;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringResources.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "id", "", "b", "(ILandroidx/compose/runtime/a;I)Ljava/lang/String;", "", "", "formatArgs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I[Ljava/lang/Object;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "count", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II[Ljava/lang/Object;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: t1.i */
/* loaded from: classes.dex */
public final class C71330i {
    @NotNull
    /* renamed from: a */
    public static final String m223056a(int i14, int i15, @NotNull Object[] objArr, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        if (C3049b.m12463J()) {
            C3049b.m12472S(523207213, i16, -1, "androidx.compose.ui.res.pluralStringResource (StringResources.android.kt:88)");
        }
        String quantityString = C71329h.m223055a(interfaceC3048a, 0).getQuantityString(i14, i15, Arrays.copyOf(objArr, objArr.length));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return quantityString;
    }

    @NotNull
    /* renamed from: b */
    public static final String m223057b(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1223887937, i15, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:32)");
        }
        String string = C71329h.m223055a(interfaceC3048a, 0).getString(i14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return string;
    }

    @NotNull
    /* renamed from: c */
    public static final String m223058c(int i14, @NotNull Object[] objArr, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        if (C3049b.m12463J()) {
            C3049b.m12472S(2071230100, i15, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:46)");
        }
        String string = C71329h.m223055a(interfaceC3048a, 0).getString(i14, Arrays.copyOf(objArr, objArr.length));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return string;
    }
}
