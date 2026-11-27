import {useEffect, useRef} from "react";

export default function DeleteThoughtForm(prop:{isDeleting:boolean, handleDeleting:()=>void, thoughtName: string}){

    const dialogRef = useRef<HTMLDialogElement>(null)
    useEffect(() => {
        if (prop.isDeleting){
            dialogRef.current?.showModal();
        }
        else
            dialogRef.current?.close();
    },[prop.isDeleting])

    return(
        <div className={"flex justify-center flex-col"}>
            <dialog ref={dialogRef} className={"m-auto backdrop:bg-black/50 bg-[#2e4285] rounded-[20px]" +
                " animate-[pop-in_0.3s_cubic-bezier(0.175,0.885,0.32,1.2)_forwards] p-5"}>
                <h1 className={"text-white"}>Are you sure you want to delete this thought
                     <b className={"text-red-600"}> {prop.thoughtName}?</b></h1>
                <div className={"grid grid-cols-2 gap-x-3"}>
                    <button onClick={prop.handleDeleting}
                            className={"px-4 border-none bg-amber-800 duration-300 cursor-pointer hover:bg-amber-600 rounded-2xl"}>Close</button>
                    <button onClick={() => console.log("fasz")}
                            className={"px-4 border-none bg-red-700 duration-300 cursor-pointer hover:bg-red-600 rounded-2xl"}>Delete</button>
                </div>
            </dialog>
        </div>
    )
}