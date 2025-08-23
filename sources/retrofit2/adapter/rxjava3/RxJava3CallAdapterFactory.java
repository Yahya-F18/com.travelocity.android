package retrofit2.adapter.rxjava3;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;
import ws3.AbstractC80833b;
import ws3.AbstractC80838f;
import ws3.AbstractC80842j;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;

/* loaded from: classes11.dex */
public final class RxJava3CallAdapterFactory extends CallAdapter.Factory {
    private final boolean isAsync;
    private final AbstractC80857y scheduler;

    private RxJava3CallAdapterFactory(AbstractC80857y abstractC80857y, boolean z14) {
        this.scheduler = abstractC80857y;
        this.isAsync = z14;
    }

    public static RxJava3CallAdapterFactory create() {
        return new RxJava3CallAdapterFactory(null, true);
    }

    public static RxJava3CallAdapterFactory createSynchronous() {
        return new RxJava3CallAdapterFactory(null, false);
    }

    public static RxJava3CallAdapterFactory createWithScheduler(AbstractC80857y abstractC80857y) {
        if (abstractC80857y != null) {
            return new RxJava3CallAdapterFactory(abstractC80857y, false);
        }
        throw new NullPointerException("scheduler == null");
    }

    @Override // retrofit2.CallAdapter.Factory
    public CallAdapter<?, ?> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        Type parameterUpperBound;
        boolean z14;
        boolean z15;
        Class<?> rawType = CallAdapter.Factory.getRawType(type);
        if (rawType == AbstractC80833b.class) {
            return new RxJava3CallAdapter(Void.class, this.scheduler, this.isAsync, false, true, false, false, false, true);
        }
        boolean z16 = rawType == AbstractC80838f.class;
        boolean z17 = rawType == AbstractC80858z.class;
        boolean z18 = rawType == AbstractC80842j.class;
        if (rawType != AbstractC80849q.class && !z16 && !z17 && !z18) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z16 ? !z17 ? z18 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type parameterUpperBound2 = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) type);
        Class<?> rawType2 = CallAdapter.Factory.getRawType(parameterUpperBound2);
        if (rawType2 == Response.class) {
            if (!(parameterUpperBound2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound2);
            z15 = false;
            z14 = false;
        } else if (rawType2 != Result.class) {
            parameterUpperBound = parameterUpperBound2;
            z14 = true;
            z15 = false;
        } else {
            if (!(parameterUpperBound2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
            parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound2);
            z15 = true;
            z14 = false;
        }
        return new RxJava3CallAdapter(parameterUpperBound, this.scheduler, this.isAsync, z15, z14, z16, z17, z18, false);
    }
}
