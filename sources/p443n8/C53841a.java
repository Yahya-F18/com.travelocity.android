package p443n8;

import androidx.window.extensions.layout.WindowLayoutComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p339j8.C36229d;
import p339j8.C36230e;
import p428m8.InterfaceC46403a;

/* compiled from: ExtensionWindowBackend.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Ln8/a;", "Lm8/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n8.a */
/* loaded from: classes12.dex */
public final class C53841a implements InterfaceC46403a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: ExtensionWindowBackend.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ln8/a$a;", "", "<init>", "()V", "Landroidx/window/extensions/layout/WindowLayoutComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lj8/d;", "adapter", "Lm8/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/window/extensions/layout/WindowLayoutComponent;Lj8/d;)Lm8/a;", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n8.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC46403a m168741a(@NotNull WindowLayoutComponent component, @NotNull C36229d adapter) {
            Intrinsics.checkNotNullParameter(component, "component");
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            int iM108363a = C36230e.f139023a.m108363a();
            return iM108363a >= 2 ? new C53845e(component) : iM108363a == 1 ? new C53844d(component, adapter) : new C53843c();
        }

        public Companion() {
        }
    }
}
