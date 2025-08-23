package lb3;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tc3.EnumC72099c;

/* compiled from: ContentDescriptions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ltc3/c;", "accessibilityRole", "", TextNodeElement.JSON_PROPERTY_TEXT, "Landroid/content/Context;", "context", "contentDescription", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltc3/c;Ljava/lang/CharSequence;Landroid/content/Context;Ljava/lang/CharSequence;)Ljava/lang/String;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: lb3.a */
/* loaded from: classes7.dex */
public final class C43392a {
    @NotNull
    /* renamed from: a */
    public static final String m136797a(@NotNull EnumC72099c accessibilityRole, @NotNull CharSequence text, @NotNull Context context, CharSequence charSequence) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(context, "context");
        if (accessibilityRole != EnumC72099c.f289050d) {
            return (charSequence == null || (string = charSequence.toString()) == null) ? text.toString() : string;
        }
        C37921a c37921aM113651c = C37921a.m113651c(context, C18376R.string.accessibility_cont_desc_role_link_TEMPLATE);
        if (charSequence == null || (string2 = charSequence.toString()) == null) {
            string2 = text.toString();
        }
        return c37921aM113651c.m113662l("link_text", string2).m113657b().toString();
    }
}
