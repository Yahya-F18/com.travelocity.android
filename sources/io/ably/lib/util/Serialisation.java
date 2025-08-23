package io.ably.lib.util;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.google.gson.C19430h;
import com.google.gson.C19434l;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.google.gson.C19437o;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.http.HttpCore;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.Message;
import io.ably.lib.types.MessageExtras;
import io.ably.lib.types.PresenceMessage;
import io.ably.lib.types.ProtocolMessage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.msgpack.core.MessagePack;
import org.msgpack.core.MessagePacker;
import px3.EnumC61563w;
import px3.InterfaceC61561u;

/* loaded from: classes11.dex */
public class Serialisation {
    public static final C19427e gson;
    public static final C19428f gsonBuilder;
    public static final C19436n gsonParser = new C19436n();
    public static HttpBodyHandler<AbstractC19433k> httpBodyHandler;
    public static HttpResponseHandler<AbstractC19433k> httpResponseHandler;
    public static final MessagePack.PackerConfig msgpackPackerConfig;
    public static final MessagePack.UnpackerConfig msgpackUnpackerConfig;

    /* renamed from: io.ably.lib.util.Serialisation$1 */
    public static /* synthetic */ class C351121 {
        static final /* synthetic */ int[] $SwitchMap$org$msgpack$value$ValueType;

        static {
            int[] iArr = new int[EnumC61563w.values().length];
            $SwitchMap$org$msgpack$value$ValueType = iArr;
            try {
                iArr[EnumC61563w.NIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.INTEGER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.BINARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.MAP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.EXTENSION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public interface FromJsonElement<T> {
        T fromJsonElement(AbstractC19433k abstractC19433k);
    }

    static {
        C19428f c19428f = new C19428f();
        gsonBuilder = c19428f;
        c19428f.m53937e(Message.class, new Message.Serializer());
        c19428f.m53937e(MessageExtras.class, new MessageExtras.Serializer());
        c19428f.m53937e(PresenceMessage.class, new PresenceMessage.Serializer());
        c19428f.m53937e(PresenceMessage.Action.class, new PresenceMessage.ActionSerializer());
        c19428f.m53937e(ProtocolMessage.Action.class, new ProtocolMessage.ActionSerializer());
        gson = c19428f.m53935c();
        msgpackPackerConfig = MessagePack.DEFAULT_PACKER_CONFIG;
        msgpackUnpackerConfig = MessagePack.DEFAULT_UNPACKER_CONFIG;
        httpResponseHandler = new HttpResponseHandler<>();
        httpBodyHandler = new HttpBodyHandler<>();
    }

    public static byte[] gsonToMsgpack(AbstractC19433k abstractC19433k) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            MessagePacker messagePackerNewPacker = msgpackPackerConfig.newPacker(byteArrayOutputStream);
            gsonToMsgpack(abstractC19433k, messagePackerNewPacker);
            messagePackerNewPacker.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            return null;
        }
    }

    public static AbstractC19433k jsonBytesToGson(byte[] bArr) {
        return (AbstractC19433k) jsonBytesToGson(bArr, AbstractC19433k.class);
    }

    public static AbstractC19433k msgpackToGson(byte[] bArr) {
        try {
            return msgpackToGson(msgpackUnpackerConfig.newUnpacker(bArr).unpackValue());
        } catch (IOException unused) {
            return null;
        }
    }

    public static <T> T jsonBytesToGson(byte[] bArr, Class<T> cls) {
        try {
            return (T) gson.m53906l(new String(bArr, "UTF-8"), cls);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static class HttpBodyHandler<T> implements HttpCore.BodyHandler<T> {
        private final FromJsonElement<T> converter;
        private final Class<T[]> klass;

        public HttpBodyHandler(Class<T[]> cls, FromJsonElement<T> fromJsonElement) {
            this.klass = cls;
            this.converter = fromJsonElement;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.ably.lib.http.HttpCore.BodyHandler
        public T[] handleResponseBody(String str, byte[] bArr) throws AblyException {
            C19430h c19430h;
            if (HttpConstants.ContentTypes.JSON.equals(str)) {
                Class<T[]> cls = this.klass;
                if (cls != null) {
                    return (T[]) ((Object[]) Serialisation.jsonBytesToGson(bArr, cls));
                }
                c19430h = (C19430h) Serialisation.jsonBytesToGson(bArr, C19430h.class);
            } else {
                if (!"application/x-msgpack".equals(str)) {
                    throw AblyException.fromThrowable(new Exception("unknown content type " + str));
                }
                c19430h = (C19430h) Serialisation.msgpackToGson(bArr);
            }
            Class<T[]> cls2 = this.klass;
            T[] tArrCast = cls2.cast(Array.newInstance(cls2.getComponentType(), c19430h.size()));
            Iterator<AbstractC19433k> it = c19430h.iterator();
            int i14 = 0;
            while (it.hasNext()) {
                AbstractC19433k next = it.next();
                FromJsonElement<T> fromJsonElement = this.converter;
                if (fromJsonElement != null) {
                    tArrCast[i14] = fromJsonElement.fromJsonElement(next);
                } else {
                    tArrCast[i14] = next;
                }
                i14++;
            }
            return tArrCast;
        }

        public <U extends AbstractC19433k> HttpBodyHandler() {
            this(null, null);
        }
    }

    public static class HttpResponseHandler<T> implements HttpCore.ResponseHandler<T> {
        private final FromJsonElement<T> converter;
        private final Class<T> klass;

        public HttpResponseHandler(Class<T> cls, FromJsonElement<T> fromJsonElement) {
            this.klass = cls;
            this.converter = fromJsonElement;
        }

        @Override // io.ably.lib.http.HttpCore.ResponseHandler
        public T handleResponse(HttpCore.Response response, ErrorInfo errorInfo) throws AblyException {
            if (errorInfo != null) {
                throw AblyException.fromErrorInfo(errorInfo);
            }
            if (HttpConstants.ContentTypes.JSON.equals(response.contentType)) {
                Class<T> cls = this.klass;
                return cls != null ? (T) Serialisation.jsonBytesToGson(response.body, cls) : (T) Serialisation.jsonBytesToGson(response.body);
            }
            if ("application/x-msgpack".equals(response.contentType)) {
                FromJsonElement<T> fromJsonElement = this.converter;
                return fromJsonElement != null ? fromJsonElement.fromJsonElement(Serialisation.msgpackToGson(response.body)) : (T) Serialisation.msgpackToGson(response.body);
            }
            throw AblyException.fromThrowable(new Exception("unknown content type " + response.contentType));
        }

        public <U extends AbstractC19433k> HttpResponseHandler() {
            this(null, null);
        }
    }

    public static AbstractC19433k msgpackToGson(InterfaceC61561u interfaceC61561u) {
        switch (C351121.$SwitchMap$org$msgpack$value$ValueType[interfaceC61561u.mo192253t().ordinal()]) {
            case 1:
                return C19434l.f64291d;
            case 2:
                return new C19437o(Boolean.valueOf(interfaceC61561u.mo192239C().mo192228J()));
            case 3:
                return new C19437o(Long.valueOf(interfaceC61561u.mo192249n().mo192229j()));
            case 4:
                return new C19437o(Double.valueOf(interfaceC61561u.mo192246N().mo192234u()));
            case 5:
                return new C19437o(interfaceC61561u.mo192238B().mo192235k());
            case 6:
                return new C19437o(Base64Coder.encodeToString(interfaceC61561u.mo192255w().mo192236l()));
            case 7:
                C19430h c19430h = new C19430h();
                Iterator<InterfaceC61561u> it = interfaceC61561u.mo192240D().iterator();
                while (it.hasNext()) {
                    c19430h.m53950u(msgpackToGson(it.next()));
                }
                return c19430h;
            case 8:
                C19435m c19435m = new C19435m();
                for (Map.Entry<InterfaceC61561u, InterfaceC61561u> entry : interfaceC61561u.mo192248i().entrySet()) {
                    c19435m.m53972u(entry.getKey().mo192238B().mo192235k(), msgpackToGson(entry.getValue()));
                }
                return c19435m;
            default:
                return null;
        }
    }

    public static void gsonToMsgpack(AbstractC19433k abstractC19433k, MessagePacker messagePacker) {
        if (abstractC19433k.m53958p()) {
            gsonToMsgpack((C19430h) abstractC19433k, messagePacker);
            return;
        }
        if (abstractC19433k.m53960s()) {
            gsonToMsgpack((C19435m) abstractC19433k, messagePacker);
        } else if (abstractC19433k.m53959q()) {
            gsonToMsgpack((C19434l) abstractC19433k, messagePacker);
        } else {
            if (abstractC19433k.m53961t()) {
                gsonToMsgpack((C19437o) abstractC19433k, messagePacker);
                return;
            }
            throw new RuntimeException("unreachable");
        }
    }

    private static void gsonToMsgpack(C19430h c19430h, MessagePacker messagePacker) {
        try {
            messagePacker.packArrayHeader(c19430h.size());
            Iterator<AbstractC19433k> it = c19430h.iterator();
            while (it.hasNext()) {
                gsonToMsgpack(it.next(), messagePacker);
            }
        } catch (IOException unused) {
        }
    }

    private static void gsonToMsgpack(C19435m c19435m, MessagePacker messagePacker) {
        try {
            Set<Map.Entry<String, AbstractC19433k>> setM53964C = c19435m.m53964C();
            messagePacker.packMapHeader(setM53964C.size());
            for (Map.Entry<String, AbstractC19433k> entry : setM53964C) {
                messagePacker.packString(entry.getKey());
                gsonToMsgpack(entry.getValue(), messagePacker);
            }
        } catch (IOException unused) {
        }
    }

    private static void gsonToMsgpack(C19434l c19434l, MessagePacker messagePacker) {
        try {
            messagePacker.packNil();
        } catch (IOException unused) {
        }
    }

    private static void gsonToMsgpack(C19437o c19437o, MessagePacker messagePacker) {
        try {
            if (c19437o.m53983v()) {
                messagePacker.packBoolean(c19437o.mo53945b());
                return;
            }
            if (c19437o.m53984y()) {
                Number numberMo53948n = c19437o.mo53948n();
                if (!(numberMo53948n instanceof BigDecimal) && !(numberMo53948n instanceof Double)) {
                    if (numberMo53948n instanceof Float) {
                        messagePacker.packFloat(numberMo53948n.floatValue());
                        return;
                    }
                    if (!(numberMo53948n instanceof BigInteger) && !(numberMo53948n instanceof Long)) {
                        if (numberMo53948n instanceof Integer) {
                            messagePacker.packInt(numberMo53948n.intValue());
                            return;
                        }
                        if (numberMo53948n instanceof Short) {
                            messagePacker.packShort(numberMo53948n.shortValue());
                            return;
                        } else if (numberMo53948n instanceof Byte) {
                            messagePacker.packByte(numberMo53948n.byteValue());
                            return;
                        } else {
                            messagePacker.packString(c19437o.mo53949o());
                            return;
                        }
                    }
                    messagePacker.packLong(numberMo53948n.longValue());
                    return;
                }
                messagePacker.packDouble(numberMo53948n.doubleValue());
                return;
            }
            messagePacker.packString(c19437o.mo53949o());
        } catch (IOException unused) {
        }
    }
}
