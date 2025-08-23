package androidx.compose.foundation.text.selection;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextSelectionColors.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\b\"\u001a\u0010\u000e\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u0012\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Ln0/u1;", "Landroidx/compose/foundation/text/selection/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "b", "()Ln0/u1;", "LocalTextSelectionColors", "Landroidx/compose/ui/graphics/Color;", "J", "DefaultSelectionColor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/text/selection/t0;", "getDefaultTextSelectionColors$annotations", "()V", "DefaultTextSelectionColors", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.u0 */
/* loaded from: classes.dex */
public final class C2633u0 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<SelectionColors> f13572a = C53482q.m167588d(null, a.f13575d, 1, null);

    /* renamed from: b */
    public static final long f13573b;

    /* renamed from: c */
    @NotNull
    public static final SelectionColors f13574c;

    /* compiled from: TextSelectionColors.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/t0;", "g", "()Landroidx/compose/foundation/text/selection/t0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.u0$a */
    public static final class a extends Lambda implements Function0<SelectionColors> {

        /* renamed from: d */
        public static final a f13575d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final SelectionColors invoke() {
            return C2633u0.f13574c;
        }
    }

    static {
        long jColor = ColorKt.Color(4282550004L);
        f13573b = jColor;
        f13574c = new SelectionColors(jColor, Color.m13120n(jColor, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC53500u1<SelectionColors> m10327b() {
        return f13572a;
    }
}
