package p421m1;

import android.view.MotionEvent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointerEvent.android.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\u000b\u001a\u00020\nH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0016\u001a\u00020\u00148\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0010\u0010\fR\u001d\u0010\u0019\u001a\u00020\u00178\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0018\u0010\fR0\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n8\u0006@@X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010!\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m122960d2 = {"Lm1/m;", "", "", "Lm1/x;", "changes", "Lm1/g;", "internalPointerEvent", "<init>", "(Ljava/util/List;Lm1/g;)V", "(Ljava/util/List;)V", "Lm1/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Lm1/g;", "d", "()Lm1/g;", "Lm1/l;", "I", OTUXParamsKeys.OT_UX_BUTTONS, "Lm1/h0;", "getKeyboardModifiers-k7X9c1A", "keyboardModifiers", "<set-?>", "e", PhoneLaunchActivity.TAG, "g", "(I)V", "type", "Landroid/view/MotionEvent;", "()Landroid/view/MotionEvent;", "motionEvent", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m1.m */
/* loaded from: classes.dex */
public final class C45868m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<PointerInputChange> changes;

    /* renamed from: b, reason: from kotlin metadata */
    public final C45856g internalPointerEvent;

    /* renamed from: c, reason: from kotlin metadata */
    public final int buttons;

    /* renamed from: d, reason: from kotlin metadata */
    public final int keyboardModifiers;

    /* renamed from: e, reason: from kotlin metadata */
    public int type;

    public C45868m(@NotNull List<PointerInputChange> list, C45856g c45856g) {
        this.changes = list;
        this.internalPointerEvent = c45856g;
        MotionEvent motionEventM144479e = m144479e();
        this.buttons = C45866l.m144472a(motionEventM144479e != null ? motionEventM144479e.getButtonState() : 0);
        MotionEvent motionEventM144479e2 = m144479e();
        this.keyboardModifiers = C45859h0.m144435b(motionEventM144479e2 != null ? motionEventM144479e2.getMetaState() : 0);
        this.type = m144475a();
    }

    /* renamed from: a */
    public final int m144475a() {
        MotionEvent motionEventM144479e = m144479e();
        if (motionEventM144479e == null) {
            List<PointerInputChange> list = this.changes;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                PointerInputChange c45883x = list.get(i14);
                if (C45870n.m144490d(c45883x)) {
                    return C45874p.INSTANCE.m144514e();
                }
                if (C45870n.m144488b(c45883x)) {
                    return C45874p.INSTANCE.m144513d();
                }
            }
            return C45874p.INSTANCE.m144512c();
        }
        int actionMasked = motionEventM144479e.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    switch (actionMasked) {
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            return C45874p.INSTANCE.m144515f();
                        case 9:
                            return C45874p.INSTANCE.m144510a();
                        case 10:
                            return C45874p.INSTANCE.m144511b();
                        default:
                            return C45874p.INSTANCE.m144516g();
                    }
                }
                return C45874p.INSTANCE.m144512c();
            }
            return C45874p.INSTANCE.m144514e();
        }
        return C45874p.INSTANCE.m144513d();
    }

    /* renamed from: b, reason: from getter */
    public final int getButtons() {
        return this.buttons;
    }

    @NotNull
    /* renamed from: c */
    public final List<PointerInputChange> m144477c() {
        return this.changes;
    }

    /* renamed from: d, reason: from getter */
    public final C45856g getInternalPointerEvent() {
        return this.internalPointerEvent;
    }

    /* renamed from: e */
    public final MotionEvent m144479e() {
        C45856g c45856g = this.internalPointerEvent;
        if (c45856g != null) {
            return c45856g.m144419c();
        }
        return null;
    }

    /* renamed from: f, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: g */
    public final void m144481g(int i14) {
        this.type = i14;
    }

    public C45868m(@NotNull List<PointerInputChange> list) {
        this(list, null);
    }
}
