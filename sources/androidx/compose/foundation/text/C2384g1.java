package androidx.compose.foundation.text;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p166d2.TextFieldValue;

/* compiled from: UndoManager.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Landroidx/compose/foundation/text/g1;", "", "", "maxStoredCharacters", "<init>", "(I)V", "Ld2/q0;", "value", "", "now", "", "e", "(Ld2/q0;J)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "b", "(Ld2/q0;)V", "g", "()Ld2/q0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "I", "getMaxStoredCharacters", "()I", "Landroidx/compose/foundation/text/g1$a;", "Landroidx/compose/foundation/text/g1$a;", "undoStack", "redoStack", "storedCharacters", "Ljava/lang/Long;", "lastSnapshot", "", PhoneLaunchActivity.TAG, "Z", "forceNextSnapshot", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.g1 */
/* loaded from: classes.dex */
public final class C2384g1 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int maxStoredCharacters;

    /* renamed from: b, reason: from kotlin metadata */
    public a undoStack;

    /* renamed from: c, reason: from kotlin metadata */
    public a redoStack;

    /* renamed from: d, reason: from kotlin metadata */
    public int storedCharacters;

    /* renamed from: e, reason: from kotlin metadata */
    public Long lastSnapshot;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean forceNextSnapshot;

    /* compiled from: UndoManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/foundation/text/g1$a;", "", "next", "Ld2/q0;", "value", "<init>", "(Landroidx/compose/foundation/text/g1$a;Ld2/q0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/g1$a;", "()Landroidx/compose/foundation/text/g1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/text/g1$a;)V", "b", "Ld2/q0;", "()Ld2/q0;", "d", "(Ld2/q0;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.g1$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public a next;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public TextFieldValue value;

        public a(a aVar, @NotNull TextFieldValue textFieldValue) {
            this.next = aVar;
            this.value = textFieldValue;
        }

        /* renamed from: a, reason: from getter */
        public final a getNext() {
            return this.next;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TextFieldValue getValue() {
            return this.value;
        }

        /* renamed from: c */
        public final void m9006c(a aVar) {
            this.next = aVar;
        }

        /* renamed from: d */
        public final void m9007d(@NotNull TextFieldValue textFieldValue) {
            this.value = textFieldValue;
        }
    }

    public C2384g1() {
        this(0, 1, null);
    }

    /* renamed from: f */
    public static /* synthetic */ void m8997f(C2384g1 c2384g1, TextFieldValue textFieldValue, long j14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            j14 = C2396i1.m9038a();
        }
        c2384g1.m9002e(textFieldValue, j14);
    }

    /* renamed from: a */
    public final void m8998a() {
        this.forceNextSnapshot = true;
    }

    /* renamed from: b */
    public final void m8999b(@NotNull TextFieldValue value) {
        TextFieldValue value2;
        this.forceNextSnapshot = false;
        a aVar = this.undoStack;
        if (Intrinsics.m123810e(value, aVar != null ? aVar.getValue() : null)) {
            return;
        }
        String strM62133h = value.m62133h();
        a aVar2 = this.undoStack;
        if (Intrinsics.m123810e(strM62133h, (aVar2 == null || (value2 = aVar2.getValue()) == null) ? null : value2.m62133h())) {
            a aVar3 = this.undoStack;
            if (aVar3 == null) {
                return;
            }
            aVar3.m9007d(value);
            return;
        }
        this.undoStack = new a(this.undoStack, value);
        this.redoStack = null;
        int length = this.storedCharacters + value.m62133h().length();
        this.storedCharacters = length;
        if (length > this.maxStoredCharacters) {
            m9001d();
        }
    }

    /* renamed from: c */
    public final TextFieldValue m9000c() {
        a aVar = this.redoStack;
        if (aVar == null) {
            return null;
        }
        this.redoStack = aVar.getNext();
        this.undoStack = new a(this.undoStack, aVar.getValue());
        this.storedCharacters += aVar.getValue().m62133h().length();
        return aVar.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9001d() {
        /*
            r2 = this;
            androidx.compose.foundation.text.g1$a r2 = r2.undoStack
            r0 = 0
            if (r2 == 0) goto La
            androidx.compose.foundation.text.g1$a r1 = r2.getNext()
            goto Lb
        La:
            r1 = r0
        Lb:
            if (r1 != 0) goto Le
            goto L25
        Le:
            if (r2 == 0) goto L1b
            androidx.compose.foundation.text.g1$a r1 = r2.getNext()
            if (r1 == 0) goto L1b
            androidx.compose.foundation.text.g1$a r1 = r1.getNext()
            goto L1c
        L1b:
            r1 = r0
        L1c:
            if (r1 == 0) goto L23
            androidx.compose.foundation.text.g1$a r2 = r2.getNext()
            goto Le
        L23:
            if (r2 != 0) goto L26
        L25:
            return
        L26:
            r2.m9006c(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2384g1.m9001d():void");
    }

    /* renamed from: e */
    public final void m9002e(@NotNull TextFieldValue value, long now) {
        if (!this.forceNextSnapshot) {
            Long l14 = this.lastSnapshot;
            if (now <= (l14 != null ? l14.longValue() : 0L) + C2387h1.m9014a()) {
                return;
            }
        }
        this.lastSnapshot = Long.valueOf(now);
        m8999b(value);
    }

    /* renamed from: g */
    public final TextFieldValue m9003g() {
        a next;
        a aVar = this.undoStack;
        if (aVar == null || (next = aVar.getNext()) == null) {
            return null;
        }
        this.undoStack = next;
        this.storedCharacters -= aVar.getValue().m62133h().length();
        this.redoStack = new a(this.redoStack, aVar.getValue());
        return next.getValue();
    }

    public C2384g1(int i14) {
        this.maxStoredCharacters = i14;
    }

    public /* synthetic */ C2384g1(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 100000 : i14);
    }
}
