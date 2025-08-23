package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.C2387h1;
import androidx.compose.foundation.text.input.C2400a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p164d0.C21029d;
import p164d0.EnumC21026a;
import p164d0.EnumC21027b;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: TextUndoManager.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0002\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a5\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\n*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Ld0/d;", "next", "b", "(Ld0/d;Ld0/d;)Ld0/d;", "Landroidx/compose/foundation/text/input/d;", "Lb0/d;", "pre", "post", "Landroidx/compose/foundation/text/input/a$a;", "changes", "", "allowMerge", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/text/input/d;Lb0/d;Lb0/d;Landroidx/compose/foundation/text/input/a$a;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld0/d;)Z", "isNewLineInsert", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.e */
/* loaded from: classes.dex */
public final class C2404e {
    /* renamed from: a */
    public static final boolean m9099a(C21029d c21029d) {
        return Intrinsics.m123810e(c21029d.getPostText(), "\n") || Intrinsics.m123810e(c21029d.getPostText(), "\r\n");
    }

    /* renamed from: b */
    public static final C21029d m9100b(@NotNull C21029d c21029d, @NotNull C21029d c21029d2) {
        if (!c21029d.getCanMerge() || !c21029d2.getCanMerge() || c21029d2.getTimeInMillis() < c21029d.getTimeInMillis() || c21029d2.getTimeInMillis() - c21029d.getTimeInMillis() >= C2387h1.m9014a() || m9099a(c21029d) || m9099a(c21029d2) || c21029d.getTextEditType() != c21029d2.getTextEditType()) {
            return null;
        }
        if (c21029d.getTextEditType() == EnumC21027b.Insert && c21029d.getIndex() + c21029d.getPostText().length() == c21029d2.getIndex()) {
            return new C21029d(c21029d.getIndex(), "", c21029d.getPostText() + c21029d2.getPostText(), c21029d.getPreSelection(), c21029d2.getPostSelection(), c21029d.getTimeInMillis(), false, 64, null);
        }
        if (c21029d.getTextEditType() == EnumC21027b.Delete && c21029d.m61624c() == c21029d2.m61624c() && (c21029d.m61624c() == EnumC21026a.Start || c21029d.m61624c() == EnumC21026a.End)) {
            if (c21029d.getIndex() == c21029d2.getIndex() + c21029d2.getPreText().length()) {
                return new C21029d(c21029d2.getIndex(), c21029d2.getPreText() + c21029d.getPreText(), "", c21029d.getPreSelection(), c21029d2.getPostSelection(), c21029d.getTimeInMillis(), false, 64, null);
            }
            if (c21029d.getIndex() == c21029d2.getIndex()) {
                return new C21029d(c21029d.getIndex(), c21029d.getPreText() + c21029d2.getPreText(), "", c21029d.getPreSelection(), c21029d2.getPostSelection(), c21029d.getTimeInMillis(), false, 64, null);
            }
        }
        return null;
    }

    /* renamed from: c */
    public static final void m9101c(@NotNull C2403d c2403d, @NotNull C5808d c5808d, @NotNull C5808d c5808d2, @NotNull C2400a.a aVar, boolean z14) {
        if (aVar.mo9078c() > 1) {
            c2403d.m9091h(new C21029d(0, c5808d.toString(), c5808d2.toString(), c5808d.getSelection(), c5808d2.getSelection(), 0L, false, 32, null));
            return;
        }
        if (aVar.mo9078c() == 1) {
            long jMo9076a = aVar.mo9076a(0);
            long jMo9077b = aVar.mo9077b(0);
            if (C81433t0.m257761h(jMo9076a) && C81433t0.m257761h(jMo9077b)) {
                return;
            }
            c2403d.m9091h(new C21029d(C81433t0.m257765l(jMo9076a), C81435u0.m257781e(c5808d, jMo9076a), C81435u0.m257781e(c5808d2, jMo9077b), c5808d.getSelection(), c5808d2.getSelection(), 0L, z14, 32, null));
        }
    }
}
