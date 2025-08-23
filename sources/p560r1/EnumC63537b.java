package p560r1;

import android.R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* compiled from: TextActionModeCallback.android.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\tj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u000b¨\u0006\u0012"}, m122960d2 = {"Lr1/b;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", "i", "order", "l", "titleResource", PhoneLaunchActivity.TAG, "g", "h", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r1.b */
/* loaded from: classes.dex */
public enum EnumC63537b {
    Copy(0),
    Paste(1),
    Cut(2),
    SelectAll(3);


    /* renamed from: d, reason: from kotlin metadata */
    public final int id;

    /* renamed from: e, reason: from kotlin metadata */
    public final int order;

    /* compiled from: TextActionModeCallback.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: r1.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f253396a;

        static {
            int[] iArr = new int[EnumC63537b.values().length];
            try {
                iArr[EnumC63537b.Copy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC63537b.Paste.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC63537b.Cut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC63537b.SelectAll.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f253396a = iArr;
        }
    }

    EnumC63537b(int i14) {
        this.id = i14;
        this.order = i14;
    }

    /* renamed from: b, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: i, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* renamed from: l */
    public final int m197875l() {
        int i14 = a.f253396a[ordinal()];
        if (i14 == 1) {
            return R.string.copy;
        }
        if (i14 == 2) {
            return R.string.paste;
        }
        if (i14 == 3) {
            return R.string.cut;
        }
        if (i14 == 4) {
            return R.string.selectAll;
        }
        throw new NoWhenBranchMatchedException();
    }
}
