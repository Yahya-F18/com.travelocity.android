package p204e9;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21375c;
import p767y7.InterfaceC84915k;

/* compiled from: AndroidSqliteDriver.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Le9/b;", "Le9/e;", "Ly7/k;", "statement", "<init>", "(Ly7/k;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "string", "", "i", "(ILjava/lang/String;)V", "R", "Lkotlin/Function1;", "Ld9/c;", "Ld9/b;", "mapper", "b", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "execute", "()J", "close", "()V", "d", "Ly7/k;", "sqldelight-android-driver_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: e9.b */
/* loaded from: classes12.dex */
public final class C24335b implements InterfaceC24338e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84915k statement;

    public C24335b(@NotNull InterfaceC84915k statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        this.statement = statement;
    }

    @Override // p204e9.InterfaceC24338e
    /* renamed from: b */
    public <R> R mo71923b(@NotNull Function1<? super InterfaceC21375c, ? extends InterfaceC21374b<R>> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        throw new UnsupportedOperationException();
    }

    @Override // p204e9.InterfaceC24338e
    public void close() throws IOException {
        this.statement.close();
    }

    @Override // p204e9.InterfaceC24338e
    public long execute() {
        return this.statement.mo22702q();
    }

    @Override // p173d9.InterfaceC21377e
    /* renamed from: i */
    public void mo62755i(int index, String string) {
        InterfaceC84915k interfaceC84915k = this.statement;
        int i14 = index + 1;
        if (string == null) {
            interfaceC84915k.mo22650L(i14);
        } else {
            interfaceC84915k.mo22656i(i14, string);
        }
    }
}
