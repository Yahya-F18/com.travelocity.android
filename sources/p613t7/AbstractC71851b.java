package p613t7;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import p767y7.InterfaceC84911g;

/* compiled from: Migration.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f¨\u0006\r"}, m122960d2 = {"Lt7/b;", "", "", "startVersion", "endVersion", "<init>", "(II)V", "Ly7/g;", "db", "", "migrate", "(Ly7/g;)V", "I", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: t7.b */
/* loaded from: classes12.dex */
public abstract class AbstractC71851b {

    @JvmField
    public final int endVersion;

    @JvmField
    public final int startVersion;

    public AbstractC71851b(int i14, int i15) {
        this.startVersion = i14;
        this.endVersion = i15;
    }

    public abstract void migrate(@NotNull InterfaceC84911g db4);
}
