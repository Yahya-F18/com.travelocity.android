package p166d2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;
import p724x1.C81402e;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: EditProcessor.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u0013*\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00048\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R$\u0010!\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u001d8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Ld2/k;", "", "<init>", "()V", "Ld2/q0;", "value", "Ld2/y0;", "textInputSession", "", "d", "(Ld2/q0;Ld2/y0;)V", "", "Ld2/i;", "editCommands", "b", "(Ljava/util/List;)Ld2/q0;", PhoneLaunchActivity.TAG, "()Ld2/q0;", "failedCommand", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ld2/i;)Ljava/lang/String;", "e", "(Ld2/i;)Ljava/lang/String;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld2/q0;", "getMBufferState$ui_text_release", "mBufferState", "Ld2/l;", "Ld2/l;", "getMBuffer$ui_text_release", "()Ld2/l;", "mBuffer", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d2.k */
/* loaded from: classes.dex */
public final class C21159k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public TextFieldValue mBufferState = new TextFieldValue(C81402e.m257547i(), C81433t0.INSTANCE.m257772a(), (C81433t0) null, (DefaultConstructorMarker) null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C21161l mBuffer = new C21161l(this.mBufferState.getText(), this.mBufferState.getSelection(), null);

    /* compiled from: EditProcessor.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/i;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld2/i;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: d2.k$a */
    public static final class a extends Lambda implements Function1<InterfaceC21155i, CharSequence> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC21155i f72935d;

        /* renamed from: e */
        public final /* synthetic */ C21159k f72936e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC21155i interfaceC21155i, C21159k c21159k) {
            super(1);
            this.f72935d = interfaceC21155i;
            this.f72936e = c21159k;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull InterfaceC21155i interfaceC21155i) {
            return (this.f72935d == interfaceC21155i ? " > " : "   ") + this.f72936e.m62085e(interfaceC21155i);
        }
    }

    @NotNull
    /* renamed from: b */
    public final TextFieldValue m62082b(@NotNull List<? extends InterfaceC21155i> editCommands) {
        InterfaceC21155i interfaceC21155i;
        InterfaceC21155i interfaceC21155i2 = null;
        try {
            int size = editCommands.size();
            int i14 = 0;
            InterfaceC21155i interfaceC21155i3 = null;
            while (i14 < size) {
                try {
                    interfaceC21155i = editCommands.get(i14);
                } catch (Exception e14) {
                    e = e14;
                    interfaceC21155i2 = interfaceC21155i3;
                }
                try {
                    interfaceC21155i.mo9339a(this.mBuffer);
                    i14++;
                    interfaceC21155i3 = interfaceC21155i;
                } catch (Exception e15) {
                    e = e15;
                    interfaceC21155i2 = interfaceC21155i;
                    throw new RuntimeException(m62083c(editCommands, interfaceC21155i2), e);
                }
            }
            C81400d c81400dM62106s = this.mBuffer.m62106s();
            long jM62096i = this.mBuffer.m62096i();
            C81433t0 c81433t0M257755b = C81433t0.m257755b(jM62096i);
            c81433t0M257755b.getPackedValue();
            C81433t0 c81433t0 = C81433t0.m257766m(this.mBufferState.getSelection()) ? null : c81433t0M257755b;
            TextFieldValue textFieldValue = new TextFieldValue(c81400dM62106s, c81433t0 != null ? c81433t0.getPackedValue() : C81435u0.m257778b(C81433t0.m257764k(jM62096i), C81433t0.m257765l(jM62096i)), this.mBuffer.m62091d(), (DefaultConstructorMarker) null);
            this.mBufferState = textFieldValue;
            return textFieldValue;
        } catch (Exception e16) {
            e = e16;
        }
    }

    /* renamed from: c */
    public final String m62083c(List<? extends InterfaceC21155i> editCommands, InterfaceC21155i failedCommand) throws IOException {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Error while applying EditCommand batch to buffer (length=" + this.mBuffer.m62095h() + ", composition=" + this.mBuffer.m62091d() + ", selection=" + ((Object) C81433t0.m257770q(this.mBuffer.m62096i())) + "):");
        Intrinsics.checkNotNullExpressionValue(sb4, "append(value)");
        sb4.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb4, "append('\\n')");
        CollectionsKt___CollectionsKt.m123298B0(editCommands, sb4, (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new a(failedCommand, this));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: d */
    public final void m62084d(@NotNull TextFieldValue value, C21188y0 textInputSession) {
        boolean zM123810e = Intrinsics.m123810e(value.getComposition(), this.mBuffer.m62091d());
        boolean z14 = true;
        boolean z15 = false;
        if (!Intrinsics.m123810e(this.mBufferState.getText(), value.getText())) {
            this.mBuffer = new C21161l(value.getText(), value.getSelection(), null);
        } else if (C81433t0.m257760g(this.mBufferState.getSelection(), value.getSelection())) {
            z14 = false;
        } else {
            this.mBuffer.m62103p(C81433t0.m257765l(value.getSelection()), C81433t0.m257764k(value.getSelection()));
            z15 = true;
            z14 = false;
        }
        if (value.getComposition() == null) {
            this.mBuffer.m62088a();
        } else if (!C81433t0.m257761h(value.getComposition().getPackedValue())) {
            this.mBuffer.m62101n(C81433t0.m257765l(value.getComposition().getPackedValue()), C81433t0.m257764k(value.getComposition().getPackedValue()));
        }
        if (z14 || (!z15 && !zM123810e)) {
            this.mBuffer.m62088a();
            value = TextFieldValue.m62127d(value, null, 0L, null, 3, null);
        }
        TextFieldValue textFieldValue = this.mBufferState;
        this.mBufferState = value;
        if (textInputSession != null) {
            textInputSession.m62272d(textFieldValue, value);
        }
    }

    /* renamed from: e */
    public final String m62085e(InterfaceC21155i interfaceC21155i) {
        if (interfaceC21155i instanceof CommitTextCommand) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("CommitTextCommand(text.length=");
            CommitTextCommand commitTextCommand = (CommitTextCommand) interfaceC21155i;
            sb4.append(commitTextCommand.m62053c().length());
            sb4.append(", newCursorPosition=");
            sb4.append(commitTextCommand.getNewCursorPosition());
            sb4.append(')');
            return sb4.toString();
        }
        if (interfaceC21155i instanceof SetComposingTextCommand) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append("SetComposingTextCommand(text.length=");
            SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) interfaceC21155i;
            sb5.append(setComposingTextCommand.m62122c().length());
            sb5.append(", newCursorPosition=");
            sb5.append(setComposingTextCommand.getNewCursorPosition());
            sb5.append(')');
            return sb5.toString();
        }
        if (interfaceC21155i instanceof SetComposingRegionCommand) {
            return interfaceC21155i.toString();
        }
        if (interfaceC21155i instanceof DeleteSurroundingTextCommand) {
            return interfaceC21155i.toString();
        }
        if (interfaceC21155i instanceof DeleteSurroundingTextInCodePointsCommand) {
            return interfaceC21155i.toString();
        }
        if (interfaceC21155i instanceof SetSelectionCommand) {
            return interfaceC21155i.toString();
        }
        if (interfaceC21155i instanceof C21165n) {
            return interfaceC21155i.toString();
        }
        if (interfaceC21155i instanceof C21149f) {
            return interfaceC21155i.toString();
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append("Unknown EditCommand: ");
        String strMo123794y = Reflection.m123839c(interfaceC21155i.getClass()).mo123794y();
        if (strMo123794y == null) {
            strMo123794y = "{anonymous EditCommand}";
        }
        sb6.append(strMo123794y);
        return sb6.toString();
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TextFieldValue getMBufferState() {
        return this.mBufferState;
    }
}
