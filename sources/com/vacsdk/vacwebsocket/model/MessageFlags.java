package com.vacsdk.vacwebsocket.model;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tB?\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012HÇ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ<\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001bJ\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b*\u0010\u001b¨\u0006-"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageFlags;", "", "", "enableUserInput", "disableUserInput", "", "interactionMode", "typeaheadType", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(IZZLjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/MessageFlags;Lqw3/d;Lpw3/f;)V", "component1", "()Z", "component2", "component3", "()Ljava/lang/String;", "component4", "copy", "(ZZLjava/lang/String;Ljava/lang/String;)Lcom/vacsdk/vacwebsocket/model/MessageFlags;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnableUserInput", "getDisableUserInput", "Ljava/lang/String;", "getInteractionMode", "getTypeaheadType", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class MessageFlags {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean disableUserInput;
    private final boolean enableUserInput;
    private final String interactionMode;
    private final String typeaheadType;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageFlags$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/MessageFlags;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<MessageFlags> serializer() {
            return MessageFlags$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ MessageFlags(int i14, boolean z14, boolean z15, String str, String str2, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, MessageFlags$$serializer.INSTANCE.getDescriptor());
        }
        this.enableUserInput = z14;
        this.disableUserInput = z15;
        if ((i14 & 4) == 0) {
            this.interactionMode = null;
        } else {
            this.interactionMode = str;
        }
        if ((i14 & 8) == 0) {
            this.typeaheadType = null;
        } else {
            this.typeaheadType = str2;
        }
    }

    public static /* synthetic */ MessageFlags copy$default(MessageFlags messageFlags, boolean z14, boolean z15, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = messageFlags.enableUserInput;
        }
        if ((i14 & 2) != 0) {
            z15 = messageFlags.disableUserInput;
        }
        if ((i14 & 4) != 0) {
            str = messageFlags.interactionMode;
        }
        if ((i14 & 8) != 0) {
            str2 = messageFlags.typeaheadType;
        }
        return messageFlags.copy(z14, z15, str, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(MessageFlags self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196970i(serialDesc, 0, self.enableUserInput);
        output.mo196970i(serialDesc, 1, self.disableUserInput);
        if (output.mo196960F(serialDesc, 2) || self.interactionMode != null) {
            output.mo196987z(serialDesc, 2, C66302x2.f265857a, self.interactionMode);
        }
        if (!output.mo196960F(serialDesc, 3) && self.typeaheadType == null) {
            return;
        }
        output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.typeaheadType);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnableUserInput() {
        return this.enableUserInput;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDisableUserInput() {
        return this.disableUserInput;
    }

    /* renamed from: component3, reason: from getter */
    public final String getInteractionMode() {
        return this.interactionMode;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTypeaheadType() {
        return this.typeaheadType;
    }

    @NotNull
    public final MessageFlags copy(boolean enableUserInput, boolean disableUserInput, String interactionMode, String typeaheadType) {
        return new MessageFlags(enableUserInput, disableUserInput, interactionMode, typeaheadType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageFlags)) {
            return false;
        }
        MessageFlags messageFlags = (MessageFlags) other;
        return this.enableUserInput == messageFlags.enableUserInput && this.disableUserInput == messageFlags.disableUserInput && Intrinsics.m123810e(this.interactionMode, messageFlags.interactionMode) && Intrinsics.m123810e(this.typeaheadType, messageFlags.typeaheadType);
    }

    public final boolean getDisableUserInput() {
        return this.disableUserInput;
    }

    public final boolean getEnableUserInput() {
        return this.enableUserInput;
    }

    public final String getInteractionMode() {
        return this.interactionMode;
    }

    public final String getTypeaheadType() {
        return this.typeaheadType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z14 = this.enableUserInput;
        ?? r04 = z14;
        if (z14) {
            r04 = 1;
        }
        int i14 = r04 * 31;
        boolean z15 = this.disableUserInput;
        int i15 = (i14 + (z15 ? 1 : z15 ? 1 : 0)) * 31;
        String str = this.interactionMode;
        int iHashCode = (i15 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.typeaheadType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageFlags(enableUserInput=" + this.enableUserInput + ", disableUserInput=" + this.disableUserInput + ", interactionMode=" + this.interactionMode + ", typeaheadType=" + this.typeaheadType + ')';
    }

    public MessageFlags(boolean z14, boolean z15, String str, String str2) {
        this.enableUserInput = z14;
        this.disableUserInput = z15;
        this.interactionMode = str;
        this.typeaheadType = str2;
    }

    public /* synthetic */ MessageFlags(boolean z14, boolean z15, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, z15, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : str2);
    }
}
