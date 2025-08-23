package p501p1;

import androidx.compose.p019ui.focus.InterfaceC3136r;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;

/* compiled from: NodeKind.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lp1/c;", "Landroidx/compose/ui/focus/r;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "", "d", "b", "Ljava/lang/Boolean;", "canFocusValue", "value", "w", "r", "(Z)V", "canFocus", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.c */
/* loaded from: classes.dex */
public final class C59254c implements InterfaceC3136r {

    /* renamed from: a */
    @NotNull
    public static final C59254c f235544a = new C59254c();

    /* renamed from: b, reason: from kotlin metadata */
    public static Boolean canFocusValue;

    /* renamed from: c */
    public final boolean m185241c() {
        return canFocusValue != null;
    }

    /* renamed from: d */
    public final void m185242d() {
        canFocusValue = null;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    /* renamed from: r */
    public void mo13073r(boolean z14) {
        canFocusValue = Boolean.valueOf(z14);
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    /* renamed from: w */
    public boolean mo13078w() {
        Boolean bool = canFocusValue;
        if (bool != null) {
            return bool.booleanValue();
        }
        C56809a.m177184c("canFocus is read before it is written");
        throw new KotlinNothingValueException();
    }
}
