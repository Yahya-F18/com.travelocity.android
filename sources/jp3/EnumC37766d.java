package jp3;

import bo3.InterfaceC6800f;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;

/* compiled from: SessionEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Ljp3/d;", "", "Lbo3/f;", "", "number", "<init>", "(Ljava/lang/String;II)V", "d", "I", "getNumber", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: jp3.d */
/* loaded from: classes10.dex */
public enum EnumC37766d implements InterfaceC6800f {
    COLLECTION_UNKNOWN(0),
    COLLECTION_SDK_NOT_INSTALLED(1),
    COLLECTION_ENABLED(2),
    COLLECTION_DISABLED(3),
    COLLECTION_DISABLED_REMOTE(4),
    COLLECTION_SAMPLED(5);


    /* renamed from: d, reason: from kotlin metadata */
    public final int number;

    EnumC37766d(int i14) {
        this.number = i14;
    }

    @Override // bo3.InterfaceC6800f
    public int getNumber() {
        return this.number;
    }
}
