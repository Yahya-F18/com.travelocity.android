package io.ably.lib.types;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import io.ably.lib.util.Serialisation;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Objects;
import org.msgpack.core.MessagePacker;
import org.msgpack.core.MessageUnpacker;
import px3.C61562v;
import px3.InterfaceC61552l;
import px3.InterfaceC61555o;
import px3.InterfaceC61561u;

/* loaded from: classes11.dex */
public final class MessageExtras {
    private static final String DELTA = "delta";
    private static final String TAG = "io.ably.lib.types.MessageExtras";
    private final DeltaExtras delta;
    private final C19435m jsonObject;

    public static class Serializer implements InterfaceC19439q<MessageExtras> {
        @Override // com.google.gson.InterfaceC19439q
        public AbstractC19433k serialize(MessageExtras messageExtras, Type type, InterfaceC19438p interfaceC19438p) {
            return messageExtras.jsonObject;
        }
    }

    public MessageExtras(C19435m c19435m) {
        this(c19435m, null);
    }

    public static MessageExtras read(MessageUnpacker messageUnpacker) throws IOException {
        DeltaExtras deltaExtras;
        InterfaceC61561u interfaceC61561u;
        InterfaceC61555o interfaceC61555oUnpackValue = messageUnpacker.unpackValue();
        if (!(interfaceC61555oUnpackValue instanceof InterfaceC61552l) || (interfaceC61561u = ((InterfaceC61552l) interfaceC61555oUnpackValue).mo192231p().get(C61562v.m192266j(DELTA))) == null) {
            deltaExtras = null;
        } else {
            if (!(interfaceC61561u instanceof InterfaceC61552l)) {
                throw new IOException("The delta extras unpacked to the wrong type \"" + interfaceC61561u.getClass() + "\" when expected a map.");
            }
            deltaExtras = DeltaExtras.read(((InterfaceC61552l) interfaceC61561u).mo192231p());
        }
        AbstractC19433k abstractC19433kMsgpackToGson = Serialisation.msgpackToGson(interfaceC61555oUnpackValue);
        if (abstractC19433kMsgpackToGson instanceof C19435m) {
            return new MessageExtras((C19435m) abstractC19433kMsgpackToGson, deltaExtras);
        }
        throw new IOException("The extras unpacked to the wrong type \"" + abstractC19433kMsgpackToGson.getClass() + "\" when expected a JsonObject.");
    }

    public C19435m asJsonObject() {
        return this.jsonObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MessageExtras.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.jsonObject, ((MessageExtras) obj).jsonObject);
    }

    public DeltaExtras getDelta() {
        return this.delta;
    }

    public int hashCode() {
        return Objects.hashCode(this.jsonObject);
    }

    public String toString() {
        return "MessageExtras{delta=" + this.delta + ", raw=" + this.jsonObject + '}';
    }

    public void write(MessagePacker messagePacker) {
        Serialisation.gsonToMsgpack((AbstractC19433k) this.jsonObject, messagePacker);
    }

    private MessageExtras(C19435m c19435m, DeltaExtras deltaExtras) {
        if (c19435m == null) {
            throw new NullPointerException("jsonObject cannot be null.");
        }
        this.jsonObject = c19435m;
        this.delta = deltaExtras;
    }

    public static MessageExtras read(C19435m c19435m) throws MessageDecodeException {
        DeltaExtras deltaExtras;
        AbstractC19433k abstractC19433kM53965D = c19435m.m53965D(DELTA);
        if (abstractC19433kM53965D instanceof C19435m) {
            deltaExtras = DeltaExtras.read((C19435m) abstractC19433kM53965D);
        } else {
            if (abstractC19433kM53965D != null) {
                throw MessageDecodeException.fromDescription("The value under the delta key is of the wrong type \"" + abstractC19433kM53965D.getClass() + "\" when expected a map.");
            }
            deltaExtras = null;
        }
        return new MessageExtras(c19435m, deltaExtras);
    }
}
